package com.scrypto.backend.controller;

import com.scrypto.backend.dto.DidRegistrationRequest;
import com.scrypto.backend.service.DidService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DidController {
    private final DidService didService;
    /**
     * 회원가입 중복 확인
     * GET /api/auth/check?email=...&phone=...&did=...
     */
    @GetMapping("/auth/check")
    public ResponseEntity<Map<String, Boolean>> checkDuplicate(@RequestParam String type, @RequestParam String value) {
        return ResponseEntity.ok(Map.of("available", !didService.checkDuplicate(type, value)));
    }

    /**
     * DID 회원가입
     * POST /api/auth/register
     * Body: { studentNo, name, email, phone, major, generation, did, documentJson }
     * - 사용자 정보를 PENDING_MEMBER 상태로 저장
     * - DID 문서를 DID 저장소에 저장
     */
    @PostMapping("/auth/register")
    public ResponseEntity<String> signUp(@RequestBody DidRegistrationRequest request) {
        try {
            didService.signUp(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("가입 신청이 완료되었습니다. 관리자 승인을 기다려주세요.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }


}
