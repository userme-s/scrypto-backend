package com.scrypto.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "positions")
@Getter
@NoArgsConstructor
public class Position {

    @Id
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;
}
