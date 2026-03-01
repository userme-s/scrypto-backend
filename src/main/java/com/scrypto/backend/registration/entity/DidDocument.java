package com.scrypto.backend.entity;

import com.scrypto.backend.converter.JsonConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "did_documents")
@Getter
@Setter
@NoArgsConstructor
public class DidDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 255)
    private String did;

    @Convert(converter = JsonConverter.class)
    @Column(name = "document_json", nullable = false, columnDefinition = "JSON")
    private Map<String, Object> documentJson;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();
}
