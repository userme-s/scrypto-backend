package com.scrypto.backend.registration.repository;

import com.scrypto.backend.registration.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    // 타입(세미나, 스터디, 프로젝트 등)별로 데이터를 찾고 싶을 때 사용합니다.
    // 예: findByType("SEMINAR")
    List<Activity> findByType(String type);
}