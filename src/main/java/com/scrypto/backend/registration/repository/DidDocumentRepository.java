package com.scrypto.backend.repository;

import com.scrypto.backend.entity.DidDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DidDocumentRepository extends JpaRepository<DidDocument, Long> {
    Optional<DidDocument> findByDid(String did);
    boolean existsByDid(String did);
}
