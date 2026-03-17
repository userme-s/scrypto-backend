package com.scrypto.backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

/**
 * JWT 생성, 파싱, 검증을 담당하는 서비스
 *
 * - 로그인 성공 후 JWT를 발급
 * - 발급된 JWT에서 사용자 정보(did, membershipRole, role)를 추출
 * - 요청에 포함된 JWT의 유효성을 검증
 */
@Service
public class JwtService {

    /**
     * JWT 서명에 사용할 비밀 키
     * - 서버만 알고 있어야 하는 값
     * - 토큰 위조 여부 검증에 사용됨
     */
    private final Key key;

    /**
     * JWT 만료 시간(ms 단위)
     * - application.properties의 jwt.expMinutes 값을 기준으로 설정
     * - 기본값은 60분
     */
    private final long expMillis;

    /**
     * JwtService 생성자
     *
     * @param secret JWT 서명용 비밀키
     * @param expMinutes 토큰 만료 시간(분 단위), 기본값 60분
     */
    public JwtService(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expMinutes:60}") long expMinutes
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expMillis = expMinutes * 60_000L;
    }

    /**
     * JWT 생성
     *
     * @param userDid 사용자 DID
     * @param membershipRole 멤버십 권한
     * @param role 추가 역할 정보
     * @return 서명된 JWT 문자열
     */
    public String createToken(String userDid, String membershipRole, String role) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expMillis);

        return Jwts.builder()
                .setSubject(userDid)
                .claim("did", userDid)
                .claim("membershipRole", membershipRole)
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * JWT에서 Claims 추출
     *
     * @param token JWT 문자열
     * @return JWT 내부의 Claims
     */
    public Claims parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * JWT에서 DID 추출
     */
    public String extractDid(String token) {
        return parseClaims(token).get("did", String.class);
    }

    /**
     * JWT에서 membershipRole 추출
     */
    public String extractMembershipRole(String token) {
        return parseClaims(token).get("membershipRole", String.class);
    }

    /**
     * JWT에서 role 추출
     */
    public String extractRole(String token) {
        return parseClaims(token).get("role", String.class);
    }

    /**
     * JWT 유효성 검증
     *
     * @param token JWT 문자열
     * @return 유효하면 true, 아니면 false
     */
    public boolean isTokenValid(String token) {
        try {
            Date expiration = parseClaims(token).getExpiration();
            return expiration != null && expiration.after(new Date());
        } catch (Exception e) {
            return false;
        }
    }
}