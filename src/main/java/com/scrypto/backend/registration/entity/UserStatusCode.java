package com.scrypto.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_status_codes")
@Getter
@NoArgsConstructor
public class UserStatusCode {

    @Id
    @Column(name = "code")
    private Integer code;

    @Column(nullable = false, length = 50)
    private String name;
}
