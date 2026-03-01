package com.scrypto.backend.registration.controller;

import com.scrypto.backend.registration.entity.Recruitment;
import com.scrypto.backend.registration.repository.RecruitmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final RecruitmentRepository recruitmentRepository;

    // 1. 모집 정보 조회 (프론트엔드 Contact 페이지용)
    @GetMapping("/recruitment")
    public List<Recruitment> getRecruitment() {
        return recruitmentRepository.findAll();
    }

    // 2. 모집 정보 수정 (관리자용)
    @PutMapping("/recruitment/{id}")
    public Recruitment updateRecruitment(@PathVariable Long id, @RequestBody Recruitment details) {
        Recruitment recruitment = recruitmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("해당 공고를 찾을 수 없습니다."));

        recruitment.setTitle(details.getTitle());
        recruitment.setStatus(details.getStatus());
        recruitment.setApplyPeriod(details.getApplyPeriod());
        recruitment.setGoogleFormUrl(details.getGoogleFormUrl());

        return recruitmentRepository.save(recruitment);
    }
}