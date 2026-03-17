package com.scrypto.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

/**
 * 사용자 관련 API 컨트롤러
 *
 * 역할
 * - 로그인된 사용자 정보 확인
 * - JWT 인증이 정상적으로 동작하는지 테스트
 *
 * 프로젝트 의미
 * - JwtAuthenticationFilter에서 설정한 Authentication 객체를 확인하는 용도
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    /**
     * 현재 로그인된 사용자 정보 조회 API
     *
     * URL: GET /api/user/me
     *
     * 처리 흐름
     * - 요청 시 JWT 필터를 통해 인증 정보가 SecurityContext에 저장됨
     * - Authentication 객체를 통해 사용자 정보 조회
     *
     * 반환값
     * - did: 사용자 식별자
     * - authenticated: 인증 여부
     */
    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {

        /**
         * 인증 정보가 없는 경우 (JWT 없음 또는 인증 실패)
         */
        if (authentication == null) {
            return ResponseEntity.status(401).body("인증 필요");
        }

        /**
         * authentication.getName()
         * → JwtAuthenticationFilter에서 principal로 넣은 did 값
         */
        return ResponseEntity.ok(
                new UserInfoResponse(authentication.getName(), true)
        );
    }

    /**
     * 사용자 정보 응답 DTO (간단한 내부 클래스)
     *
     * did: 사용자 식별자
     * authenticated: 인증 여부
     */
    static class UserInfoResponse {
        public String did;
        public boolean authenticated;

        public UserInfoResponse(String did, boolean authenticated) {
            this.did = did;
            this.authenticated = authenticated;
        }
    }
}