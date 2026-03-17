package com.scrypto.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/test")
    public ResponseEntity<?> adminTest() {
        return ResponseEntity.ok("관리자 접근 성공");
    }
}