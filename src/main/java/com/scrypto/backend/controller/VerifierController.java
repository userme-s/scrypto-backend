package com.scrypto.backend.controller;

import com.scrypto.backend.dto.VerifyPresentationRequest;
import com.scrypto.backend.dto.VerifyPresentationResponse;
import com.scrypto.backend.security.JwtService;
import com.scrypto.backend.service.ChallengeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * VP(Verifiable Presentation) 검증 및 로그인 처리를 담당하는 컨트롤러
 *
 * - DID 기반 로그인에서 실제 인증이 완료되는 단계
 * - challenge 검증 + 서명 검증 후 JWT 발급
 */
@RestController
@RequestMapping("/api/verifier")
public class VerifierController {

    /**
     * challenge 발급 및 검증을 담당하는 서비스
     */
    private final ChallengeService challengeService;

    /**
     * JWT 생성 및 검증을 담당하는 서비스
     */
    private final JwtService jwtService;

    public VerifierController(ChallengeService challengeService, JwtService jwtService) {
        this.challengeService = challengeService;
        this.jwtService = jwtService;
    }

    /**
     * VP 검증 API
     *
     * URL: POST /api/verifier/verify-presentation
     *
     * 처리 흐름:
     * 1. 요청값 검증
     * 2. challenge 검증 (재사용 방지 포함)
     * 3. VP 서명 검증
     * 4. 사용자 권한 설정
     * 5. JWT 발급
     */
    @PostMapping("/verify-presentation")
    public ResponseEntity<VerifyPresentationResponse> verifyPresentation(
            @RequestBody VerifyPresentationRequest request) {

        /**
         * challenge 값 검증
         * - challenge는 필수값이며, 없으면 요청을 처리할 수 없음
         */
        if (request == null || request.getChallenge() == null || request.getChallenge().isBlank()) {
            return ResponseEntity.badRequest().body(
                    new VerifyPresentationResponse(false, null, null, "challenge is required")
            );
        }

        /**
         * presentation 및 DID 값 검증
         * - presentation.id를 사용자 식별자(DID)로 사용
         */
        if (request.getPresentation() == null ||
                request.getPresentation().getId() == null ||
                request.getPresentation().getId().isBlank()) {

            return ResponseEntity.badRequest().body(
                    new VerifyPresentationResponse(false, null, null, "presentation.id is required")
            );
        }

        /**
         * DID 추출 (사용자 식별값)
         */
        String did = request.getPresentation().getId();

        /**
         * challenge 검증 및 소비 처리
         *
         * - 서버가 발급한 challenge와 일치하는지 확인
         * - 검증 성공 시 해당 challenge는 재사용 불가능하도록 제거됨
         */
        boolean ok = challengeService.verifyAndConsume(did, request.getChallenge());

        /**
         * challenge 검증 실패 → 인증 실패 처리
         */
        if (!ok) {
            return ResponseEntity.status(401).body(
                    new VerifyPresentationResponse(false, null, null, "유효하지 않은 Challenge입니다.")
            );
        }

        /**
         * VP 서명 검증
         *
         * 현재는 임시로 true 처리
         * → 추후 DID Document 조회 및 공개키 기반 검증으로 교체 예정
         */
        // TODO: 리졸브 로직 연결 후 교체
        boolean signatureValid = true;

        /**
         * 서명 검증 실패 시 인증 거부
         */
        if (!signatureValid) {
            return ResponseEntity.status(401).body(
                    new VerifyPresentationResponse(false, null, null, "VP 서명 검증 실패")
            );
        }

        /**
         * 사용자 권한 설정 (임시 로직)
         *
         * - 특정 DID는 ADMIN
         * - 그 외는 MEMBER
         *
         * → 추후 DB 또는 VC 기반으로 권한 결정하도록 확장 가능
         */
        String membershipRole = did.equals("did:scrypto:test-123") ? "ADMIN" : "MEMBER";

        /**
         * 기본 역할 설정 (현재는 MEMBER 고정)
         */
        String role = "MEMBER";

        /**
         * JWT 발급
         *
         * - did: 사용자 식별자
         * - membershipRole: 접근 권한 판단에 사용
         * - role: 추가 역할 정보
         */
        String token = jwtService.createToken(did, membershipRole, role);

        /**
         * 로그인 성공 응답 생성
         *
         * - success: 인증 성공 여부
         * - token: JWT 토큰
         * - role: 사용자 역할
         * - message: 결과 메시지
         */
        VerifyPresentationResponse resp =
                new VerifyPresentationResponse(true, token, role, "로그인 성공");

        return ResponseEntity.ok(resp);
    }
}