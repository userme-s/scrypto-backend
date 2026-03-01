package com.scrypto.backend.controller;

import com.scrypto.backend.dto.RejectRequest;
import com.scrypto.backend.entity.User;
import com.scrypto.backend.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    /**
     * 전체 사용자 목록 조회
     * GET /api/admin/users
     */
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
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
    @PutMapping("/users/{id}/approve")
    public ResponseEntity<?> approveUser(@PathVariable Long id) {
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
            User rejected = adminService.rejectUser(request);
            return ResponseEntity.ok(rejected);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
