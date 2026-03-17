package com.scrypto.backend.dto;

import com.scrypto.backend.enums.UserRole;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class MemberResponse {

    private Long id;
    private String name;
    private String student_no;
    private String major;
    private String generation;
    private String email;
    private String phone;
    private Integer team_id;
    private String department_name;
    private Integer position_id;
    private String position;
    private Integer status_code;
    private String memberStatus;
    private UserRole role;
    private String did;
    private LocalDate club_joined_at;
    private LocalDate vcIssuedDate;
    private LocalDate vcExpiryDate;
}
