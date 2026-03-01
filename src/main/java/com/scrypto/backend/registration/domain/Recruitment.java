package com.scrypto.backend.registration.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Recruitment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;         // 예: "2025학년도 신입 부원 모집"
    private String status;        // "ON" 또는 "OFF"
    private String applyPeriod;   // "3월 1일 ~ 3월 10일"
    private String googleFormUrl; // 구글 폼 링크
}