package com.scrypto.backend.repository;

import com.scrypto.backend.entity.User;
import com.scrypto.backend.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByStudentNo(String studentNo);
    Optional<User> findByDid(String did);

    // 거절된 사용자는 학번이 변형되므로 REJECTED_USER를 제외하고 중복 확인
    boolean existsByStudentNoAndRoleNot(String studentNo, UserRole role);

    // 중복 확인
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    // 관리자용: role별 사용자 목록 조회
    List<User> findAllByRole(UserRole role);
}
