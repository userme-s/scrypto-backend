package com.scrypto.backend.contact.controller;

import com.scrypto.backend.contact.dto.ContactRequestDto;
import com.scrypto.backend.contact.entity.Contact;
import com.scrypto.backend.contact.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactRepository contactRepository;

    // 1. 일반 사용자용: 현재 모집 정보 조회
    @GetMapping
    public ResponseEntity<Contact> getContactInfo() {
        Contact contact = contactRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("공고 정보가 존재하지 않습니다."));
        return ResponseEntity.ok(contact);
    }

    // 2. 관리자 전용: 모집 정보 수정 (PATCH 방식)
    @PatchMapping("/admin")
    public ResponseEntity<String> updateContactInfo(@RequestBody ContactRequestDto dto) {
        // 기존 1번 데이터를 가져와서 수정, 없으면 새로 생성
        Contact contact = contactRepository.findById(1L)
                .orElseGet(() -> new Contact());

        contact.updateInfo(dto);
        contactRepository.save(contact);

        return ResponseEntity.ok("성공적으로 수정되었습니다.");
    }
}