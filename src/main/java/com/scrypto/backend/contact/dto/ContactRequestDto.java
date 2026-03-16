package com.scrypto.backend.contact.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
public class ContactRequestDto {
    private String title;
    private boolean isOpened;
    private String period;
    private String googleFormLink;
}