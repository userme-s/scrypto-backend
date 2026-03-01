package com.scrypto.backend.registration.controller;

import com.scrypto.backend.registration.entity.Activity;
import com.scrypto.backend.registration.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ActivityRepository activityRepository;

    // 모든 활동 조회
    @GetMapping
    public List<Activity> getAllActivities() {
        return activityRepository.findAll();
    }

    // 활동 추가 (세미나, 스터디 등 업로드)
    @PostMapping
    public Activity createActivity(@RequestBody Activity activity) {
        return activityRepository.save(activity);
    }

    // 활동 삭제
    @DeleteMapping("/{id}")
    public void deleteActivity(@PathVariable Long id) {
        activityRepository.deleteById(id);
    }
}

