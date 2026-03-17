package com.scrypto.backend;

import com.scrypto.backend.security.JwtAuthenticationFilter;
import com.scrypto.backend.security.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * API 요청에 대한 Spring Security 설정
     *
     * 적용 대상
     * - "/api/**" 경로로 들어오는 모든 요청
     *
     * 인증 방식
     * - JWT 기반 Stateless 인증
     * - 서버에 세션을 저장하지 않고 토큰으로 인증 처리
     *
     * 프로젝트 역할
     * - DID 로그인 이후 발급된 JWT를 이용해 사용자 인증 유지
     * - 사용자 / 관리자 권한에 따라 API 접근 제어
     */
    @Bean
    @Order(1)
    public SecurityFilterChain apiChain(HttpSecurity http, JwtService jwtService) throws Exception {

        /**
         * JWT 인증 필터 생성
         *
         * 역할
         * - 요청 헤더의 JWT 토큰을 검증
         * - 유효한 경우 SecurityContext에 인증 정보 저장
         *
         * 실행 위치
         * - UsernamePasswordAuthenticationFilter 이전에 실행됨
         */
        JwtAuthenticationFilter jwtFilter = new JwtAuthenticationFilter(jwtService);

        http
                /**
                 * "/api/**" 경로에만 해당 Security 설정 적용
                 */
                .securityMatcher("/api/**")

                /**
                 * CSRF 보호 비활성화
                 *
                 * 이유
                 * - JWT 기반 인증에서는 CSRF 토큰을 사용하지 않음
                 * - REST API 서버이기 때문에 필요 없음
                 */
                .csrf(csrf -> csrf.disable())

                /**
                 * 세션 사용 안함 (Stateless)
                 *
                 * 이유
                 * - JWT로 인증 상태를 관리하기 때문에 서버 세션 불필요
                 */
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                /**
                 * 기본 인증 방식 비활성화
                 */
                .httpBasic(b -> b.disable())

                /**
                 * form 로그인 비활성화
                 */
                .formLogin(f -> f.disable())

                /**
                 * API 접근 권한 설정
                 */
                .authorizeHttpRequests(auth -> auth

                        /**
                         * 인증 없이 접근 허용
                         * - 로그인, 회원가입, DID 인증 관련 API
                         */
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/verifier/**").permitAll()
                        .requestMatchers("/api/vdr/**").permitAll()

                        /**
                         * 관리자 권한 필요
                         */
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        /**
                         * 로그인 사용자만 접근 가능
                         */
                        .requestMatchers("/api/user/**").authenticated()

                        /**
                         * 그 외 모든 요청은 인증 필요
                         */
                        .anyRequest().authenticated()
                )

                /**
                 * JWT 필터 등록
                 *
                 * UsernamePasswordAuthenticationFilter 전에 실행
                 * 매 요청마다 JWT 검증 수행
                 */
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}