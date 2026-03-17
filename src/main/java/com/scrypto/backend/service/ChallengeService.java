package com.scrypto.backend.service;

import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Challenge 발급 및 검증을 담당하는 서비스
 *
 * ✔ 역할
 * - DID 기반 로그인에서 사용되는 challenge 생성
 * - 사용자별 challenge 저장
 * - 로그인 시 challenge 검증 및 소비 처리
 *
 * ✔ 왜 필요한가?
 * - DID 인증은 비밀번호 대신 Challenge-Response 방식 사용
 * - 서버가 challenge를 주고, 사용자가 이를 서명하여 본인임을 증명
 *
 * ✔ 보안 특징
 * - challenge는 일회성 (한 번 사용 후 삭제)
 * - 이를 통해 replay attack(재전송 공격) 방지
 */
@Service
public class ChallengeService {

    /**
     * DID → challenge 저장소
     *
     * ✔ 구조
     * - key: 사용자 DID
     * - value: 발급된 challenge
     *
     * ✔ 현재 구현
     * - 메모리 기반 (ConcurrentHashMap)
     *
     * ✔ 특징
     * - thread-safe (동시 요청 안전)
     *
     * ✔ 추후 개선 가능
     * - Redis / DB로 확장 가능 (서버 재시작 시 데이터 유지)
     */
    private final ConcurrentHashMap<String, String> store = new ConcurrentHashMap<>();


    /**
     * challenge 발급 및 저장
     *
     * @param did 사용자 식별자
     * @return 생성된 challenge 값
     *
     * ✔ 처리 흐름
     * 1. DID 유효성 검증
     * 2. 랜덤 challenge 생성 (UUID)
     * 3. store에 저장 (DID → challenge)
     * 4. challenge 반환
     *
     * ✔ 특징
     * - challenge는 매 요청마다 새로 생성됨
     * - 예측 불가능한 값으로 생성되어 보안성 확보
     */
    public String issueChallenge(String did) {
        if (did == null || did.isBlank()) {
            throw new IllegalArgumentException("did is required");
        }

        /**
         * 랜덤 challenge 생성
         */
        String challenge = UUID.randomUUID().toString();

        /**
         * DID를 key로 challenge 저장
         */
        store.put(did, challenge);

        return challenge;
    }


    /**
     * challenge 검증 및 소비 처리
     *
     * @param did 사용자 식별자
     * @param challenge 클라이언트가 제출한 challenge
     * @return 검증 성공 여부
     *
     * ✔ 처리 흐름
     * 1. 입력값 검증
     * 2. 저장된 challenge 조회
     * 3. 제출된 challenge와 비교
     * 4. 일치하면 삭제 (consume)
     *
     * ✔ 보안 포인트
     * - challenge는 1회 사용 후 삭제
     * → 동일 challenge 재사용 불가능
     * → replay attack 방지
     */
    public boolean verifyAndConsume(String did, String challenge) {
        if (did == null || did.isBlank() || challenge == null || challenge.isBlank()) {
            return false;
        }

        /**
         * 저장된 challenge 조회
         */
        String saved = store.get(did);
        /**
         * 저장된 값이 없으면 실패
         */
        if (saved == null) return false;

        /**
         * challenge 값 비교
         */
        boolean ok = saved.equals(challenge);

        /**
         * 검증 성공 시 challenge 삭제 (일회성 보장)
         */
        if (ok) {
            store.remove(did);
        }

        return ok;
    }
}