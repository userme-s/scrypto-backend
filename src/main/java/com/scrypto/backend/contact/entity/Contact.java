package com.scrypto.backend.contact.entity;

import com.scrypto.backend.contact.dto.ContactRequestDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@Getter
@NoArgsConstructor
@DynamicUpdate
public class Contact {

    @Id
    private Long id = 1L; // 고정된 ID로 단일 공고 관리

    private String title;          // 예: "2025학년도 신입 부원 모집"
    private boolean isOpened;      // ON(true) / OFF(false)
    private String period;         // 예: "3월 1일 ~ 3월 10일"
    private String googleFormLink; // 실제 지원 링크

    // 수정을 위한 편의 메서드
    public void updateInfo(ContactRequestDto dto) {
        this.title = dto.getTitle();
        this.isOpened = dto.isOpened();
        this.period = dto.getPeriod();
        this.googleFormLink = dto.getGoogleFormLink();
    }
}