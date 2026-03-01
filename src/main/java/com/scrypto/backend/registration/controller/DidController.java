package com.scrypto.backend.controller;

import com.scrypto.backend.dto.DidRegistrationRequest;
import com.scrypto.backend.dto.DuplicateCheckResponse;
import com.scrypto.backend.service.DidService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DidController {

    private final DidService didService;

    /**
     * DID 회원가입
     * POST /api/auth/register
     * Body: { studentNo, name, email, phone, major, generation, did, documentJson }
     * - 사용자 정보를 PENDING_MEMBER 상태로 저장
     * - DID 문서를 DID 저장소에 저장
     */
    /**
     * 회원가입 중복 확인
     * GET /api/auth/check?email=...&phone=...&did=...
     */
    @GetMapping("/auth/check")
    public ResponseEntity<DuplicateCheckResponse> checkDuplicate(
            @RequestParam String email,
            @RequestParam(required = false) String phone,
            @RequestParam String did) {
        return ResponseEntity.ok(didService.checkDuplicate(email, phone, did));
    }

    @PostMapping("/auth/register")
    public ResponseEntity<String> signUp(@RequestBody DidRegistrationRequest request) {
        try {
            didService.signUp(request);
            return ResponseEntity.ok("회원가입 요청이 완료되었습니다. 관리자 승인을 기다려주세요.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


}
