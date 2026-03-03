package com.scrypto.backend.project.repository;

import com.scrypto.backend.project.entity.Recruitment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecruitmentRepository extends JpaRepository<Recruitment, Long> {
}