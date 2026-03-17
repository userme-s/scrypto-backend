package com.scrypto.backend.controller;

import com.scrypto.backend.dto.ChallengeRequest;
import com.scrypto.backend.dto.ChallengeResponse;
import com.scrypto.backend.service.ChallengeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 인증 관련 API를 담당하는 컨트롤러
 *
 * 역할
 * - DID 기반 로그인 프로세스 시작
 * - 사용자에게 challenge 값을 발급
 *
 * 프로젝트 흐름
 * 1. 사용자가 DID를 서버에 전달
 * 2. 서버가 challenge 생성
 * 3. 클라이언트(지갑)가 challenge에 서명
 * 4. 이후 검증 단계에서 로그인 처리 (JWT 발급)
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    /**
     * challenge 생성 및 관리 서비스
     */
    private final ChallengeService challengeService;

    public AuthController(ChallengeService challengeService) {
        this.challengeService = challengeService;
    }

    /**
     * challenge 발급 API
     *
     * URL: POST /api/auth/challenge
     *
     * 요청
     * - DID (사용자 식별자)
     *
     * 응답
     * - challenge (랜덤 문자열)
     *
     * - DID 인증에서는 비밀번호 대신 challenge-response 방식 사용
     * - 서버가 challenge를 주고, 사용자가 이를 서명하여 본인임을 증명
     */
    @PostMapping("/challenge")
    public ResponseEntity<ChallengeResponse> challenge(@RequestBody ChallengeRequest request) {

        /**
         * 요청 데이터 검증
         * - request 또는 DID 값이 없으면 잘못된 요청으로 처리
         */
        if (request == null || request.getDid() == null || request.getDid().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        /**
         * DID를 기반으로 challenge 생성
         *
         * - challenge는 일회성 값
         * - 이후 서명 검증 단계에서 사용됨
         */
        String challenge = challengeService.issueChallenge(request.getDid());

        /**
         * 생성된 challenge를 클라이언트에 반환
         */
        return ResponseEntity.ok(new ChallengeResponse(challenge));
    }
}