package com.scrypto.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RejectRequest {
    private Long userId;    // 거절할 부원 아이디
    private String reason;  // 거절 사유 (선택)
}
