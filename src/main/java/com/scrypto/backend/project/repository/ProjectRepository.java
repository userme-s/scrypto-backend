package com.scrypto.backend.project.repository;

import com.scrypto.backend.project.entity.ProjectItem;
import com.scrypto.backend.project.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<ProjectItem, Long> {
    // 모든 프로젝트를 순서(sequence) 오름차순으로 조회
    List<ProjectItem> findAllByOrderBySequenceAsc();

    // 여러 ID를 한꺼번에 삭제 (일괄 삭제)
    void deleteByIdIn(List<Long> ids);
}