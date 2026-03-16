package com.scrypto.backend.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class DidRegistrationRequest {
    private String name;                    // 이름
    private String student_no;               // 학번
    private String major;                   // 전공
    private String generation;              // 기수
    private String email;                   // 이메일
    private String phone;                   // 전화번호
    private Integer team_id;                // 팀 ID
    private Integer position_id;            // 포지션 ID
    private String did;                     // DID 식별자 (예: did:example:abc123)
    private Integer status_code;            // 상태 코드
    private Map<String, Object> didDocument; // DID 문서 (JSON 객체)
}
