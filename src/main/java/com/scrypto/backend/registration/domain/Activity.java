package com.scrypto.backend.registration.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // SEMINAR, STUDY, PROJECT, EVENT 구분

    private String title; // 세미나명, 스터디명, 프로젝트명, 행사명

    private Integer eventYear; // 연도

    private String period; // 발표 일자, 진행 기간 (Text)

    private String target; // 발표 주체, 참여 대상, 참여 팀

    @Column(columnDefinition = "TEXT")
    private String summary; // 발표 주제, 스터디 소개, 기대 효과

    @Column(columnDefinition = "TEXT")
    private String description; // 프로젝트 설명, 활동 소개

    private String techStack; // ["React", "AWS"] 같은 JSON 배열을 문자열로 저장

    private String imageUrl; // 현장 갤러리 사진 URL
}