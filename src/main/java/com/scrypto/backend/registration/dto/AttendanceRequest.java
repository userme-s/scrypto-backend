package com.scrypto.backend.registration.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class AttendanceRequest {
    private String studentId;
    private String activityId;
    private String id; // VC의 고유 ID (예: urn:uuid:...)
    private Map<String, Object> credentialSubject; // 회원 정보 (id, clubName 등)
}