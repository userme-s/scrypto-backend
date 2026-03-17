package com.scrypto.backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * JWT 기반 사용자 인증을 처리하는 필터
 *
 * - 요청 헤더의 Authorization 값을 확인하여 Bearer 토큰을 추출한다.
 * - JWT가 유효하면 토큰 안의 DID와 membership role을 읽어온다.
 * - 읽어온 정보를 기반으로 Spring Security 인증 객체를 생성한다.
 * - 생성한 인증 객체를 SecurityContext에 저장하여
 *   이후 요청 처리 과정에서 로그인된 사용자로 인식되도록 한다.
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    /**
     * JWT 생성, 검증, 클레임 추출을 담당하는 서비스
     */
    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    /**
     * 모든 요청마다 한 번 실행되는 JWT 인증 처리 메서드
     *
     * 처리 순서
     * 1. Authorization 헤더 확인
     * 2. Bearer 토큰인지 검사
     * 3. 토큰 유효성 검증
     * 4. DID와 membershipRole 추출
     * 5. Authentication 객체 생성
     * 6. SecurityContext에 저장
     * 7. 다음 필터로 요청 전달
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        /**
         * 요청 헤더에서 Authorization 값 조회
         * 예: Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
         */
        String authHeader = request.getHeader("Authorization");

        /**
         * Authorization 헤더가 존재하고 Bearer 형식인 경우에만 JWT 인증 수행
         */
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            try {
                /**
                 * 토큰이 유효한 경우에만 사용자 정보 추출
                 */
                if (jwtService.isTokenValid(token)) {
                    String did = jwtService.extractDid(token);
                    String membershipRole = jwtService.extractMembershipRole(token);

                    /**
                     * membershipRole이 존재할 경우 권한 정보를 포함한 인증 객체 생성
                     */
                    if (membershipRole != null) {
                        UsernamePasswordAuthenticationToken authentication =
                                new UsernamePasswordAuthenticationToken(
                                        did,
                                        null,
                                        List.of(new SimpleGrantedAuthority("ROLE_" + membershipRole.toUpperCase()))
                                );

                        /**
                         * 현재 요청의 인증 정보를 SecurityContext에 저장
                         * 이후 Spring Security가 로그인된 사용자로 인식함
                         */
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                    }
                }
            } catch (Exception e) {
                /**
                 * JWT 파싱 또는 검증 중 오류 발생 시 로그 기록
                 * 인증 정보는 저장하지 않고 다음 필터로 진행
                 */
                logger.warn("JWT 인증 처리 중 예외 발생", e);
            }
        }

        /**
         * 다음 필터로 요청 전달
         */
        filterChain.doFilter(request, response);
    }
}