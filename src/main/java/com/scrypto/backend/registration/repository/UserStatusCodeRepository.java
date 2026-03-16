package com.scrypto.backend.repository;

import com.scrypto.backend.entity.UserStatusCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStatusCodeRepository extends JpaRepository<UserStatusCode, Integer> {
}
