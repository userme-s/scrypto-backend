package com.scrypto.backend.project.controller;

import com.scrypto.backend.project.entity.ProjectItem;
import com.scrypto.backend.project.dto.ProjectRequestDto;
import com.scrypto.backend.project.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // 1. 프로젝트 목록 조회 (전체)
    @GetMapping
    public ResponseEntity<List<ProjectItem>> getProjectList() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // 2. 새 게시물 등록 (관리자)
    @PostMapping
    public ResponseEntity<String> createProject(@RequestBody ProjectRequestDto dto) {
        projectService.saveProject(dto);
        return ResponseEntity.ok("등록이 완료되었습니다.");
    }

    // 3. 게시물 수정 (관리자)
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProject(@PathVariable Long id, @RequestBody ProjectRequestDto dto) {
        projectService.updateProject(id, dto);
        return ResponseEntity.ok("수정이 완료되었습니다.");
    }

    // 4. 게시물 일괄 삭제 (관리자)
    @DeleteMapping
    public ResponseEntity<String> deleteBatch(@RequestBody List<Long> ids) {
        projectService.deleteProjects(ids);
        return ResponseEntity.ok("선택한 항목들이 삭제되었습니다.");
    }

    // 5. 게시물 순서 변경 (관리자)
    @PatchMapping("/reorder")
    public ResponseEntity<String> reorder(@RequestParam Long id, @RequestParam Integer newSequence) {
        projectService.reorderProject(id, newSequence);
        return ResponseEntity.ok("순서가 변경되었습니다.");
    }
}