package com.scrypto.backend.entity;

import com.scrypto.backend.enums.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_users_status_code", columnList = "status_code"),
        @Index(name = "idx_users_team",        columnList = "team_id"),
        @Index(name = "idx_users_position",    columnList = "position_id")
})
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.PENDING_MEMBER;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "student_no", nullable = false, unique = true, length = 50)
    private String studentNo;

    @Column(length = 30)
    private String phone;

    @Column(length = 100)
    private String major;

    @Column(length = 100)
    private String generation;

    @Column(name = "club_joined_at")
    private LocalDate clubJoinedAt;

    @Column(name = "team_id")
    private Integer teamId;

    @Column(name = "position_id")
    private Integer positionId;

    @Column(name = "vc_valid_until")
    private LocalDate vcValidUntil;

    @Column(name = "status_code", nullable = false)
    private Integer statusCode = 1;

    @Column(nullable = false, unique = true, length = 255)
    private String did;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();
}
