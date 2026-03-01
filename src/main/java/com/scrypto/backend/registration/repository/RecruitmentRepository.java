package com.scrypto.backend.registration.repository;

import com.scrypto.backend.registration.entity.Recruitment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecruitmentRepository extends JpaRepository<Recruitment, Long> {
}