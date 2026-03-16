package com.scrypto.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DuplicateCheckResponse {
    private boolean emailDuplicated;   // true = 중복 있음
    private boolean phoneDuplicated;
    private boolean didDuplicated;
}
