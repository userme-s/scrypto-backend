package com.scrypto.backend.registration.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class DidStorage {
    @Id
    private String did; // did:scrypto:member123 (PK)

    @Column(columnDefinition = "TEXT")
    private String document; // DID Document JSON 전체
}