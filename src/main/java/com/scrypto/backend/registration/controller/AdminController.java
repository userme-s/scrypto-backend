package com.scrypto.backend.controller;

import com.scrypto.backend.dto.MemberResponse;
import com.scrypto.backend.dto.RejectRequest;
import com.scrypto.backend.entity.User;
import com.scrypto.backend.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    /**
     * role별로 사용자 조회 및 전체 사용자 목록 조회
     * GET /api/admin/members
     */
    @GetMapping("/members")
    public ResponseEntity<List<MemberResponse>> getUsers(@RequestParam String role) {
        return ResponseEntity.ok(adminService.getUsers(role));
    }

    /**
     * 가입 대기 사용자 목록 조회 (PENDING_MEMBER)
     * GET /api/admin/users/pending
     */
    @GetMapping("/users/pending")
    public ResponseEntity<List<User>> getPendingUsers() {
        return ResponseEntity.ok(adminService.getPendingUsers());
    }

    /**
     * 가입 수락: PENDING_MEMBER → MEMBER
     * PUT /api/admin/users/{id}/approve
     */
    @PostMapping("/approve")
    public ResponseEntity<?> approveUser(@RequestBody Long id) {
        try {
            User approved = adminService.approveUser(id);
            return ResponseEntity.ok(approved);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 가입 거절: PENDING_MEMBER → REJECTED_USER + unique 필드 suffix 처리
     * POST /api/admin/reject
     * Body: { userId, reason(선택) }
     */
    @PostMapping("/reject")
    public ResponseEntity<?> rejectUser(@RequestBody RejectRequest request) {
        try {
            adminService.rejectUser(request);
            return ResponseEntity.ok(Map.of("message", "가입 요청이 거절되었습니다."));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
