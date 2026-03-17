package com.scrypto.backend.project.service;

import com.scrypto.backend.project.dto.ProjectRequestDto;
import com.scrypto.backend.project.entity.ProjectItem;
import com.scrypto.backend.project.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projectRepository;

    // 전체 목록 조회
    public List<ProjectItem> getAllProjects() {
        return projectRepository.findAllByOrderBySequenceAsc();
    }

    // 새 게시물 등록
    @Transactional
    public void saveProject(ProjectRequestDto dto) {
        // 마지막 sequence 번호를 조회해 +1 하는 로직을 추가하면 좋습니다.
        ProjectItem item = dto.toEntity();
        projectRepository.save(item);
    }

    // 게시물 수정
    @Transactional
    public void updateProject(Long id, ProjectRequestDto dto) {
        ProjectItem item = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시물이 없습니다. id=" + id));

        item.update(dto.getCategory(), dto.getTitle(), dto.getYear(), dto.getPeriod(),
                dto.getTarget(), dto.getDescription(), dto.getTechStack(), dto.getImageUrl());
    }

    // 게시물 일괄 삭제
    @Transactional
    public void deleteProjects(List<Long> ids) {
        projectRepository.deleteByIdIn(ids);
    }

    // 순서 변경 (간단한 예시: 특정 아이템의 순서 값을 직접 변경)
    @Transactional
    public void reorderProject(Long id, Integer newSequence) {
        ProjectItem item = projectRepository.findById(id).orElseThrow();
        item.setSequence(newSequence);
    }
}