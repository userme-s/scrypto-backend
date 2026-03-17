package com.scrypto.backend.service;

import com.scrypto.backend.dto.MemberResponse;
import com.scrypto.backend.dto.RejectRequest;
import com.scrypto.backend.entity.User;
import com.scrypto.backend.enums.UserRole;
import com.scrypto.backend.repository.PositionRepository;
import com.scrypto.backend.repository.TeamRepository;
import com.scrypto.backend.repository.UserRepository;
import com.scrypto.backend.repository.UserStatusCodeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final TeamRepository teamRepository;
    private final PositionRepository positionRepository;
    private final UserStatusCodeRepository userStatusCodeRepository;

    /**
     * 가입 대기 중인 사용자 목록 조회 (PENDING_MEMBER)
     */
    @Transactional(readOnly = true)
    public List<User> getPendingUsers() {
        return userRepository.findAllByRole(UserRole.PENDING_MEMBER);
    }

    /**
     * 전체 사용자 목록 조회
     */
    @Transactional(readOnly = true)
    public List<MemberResponse> getUsers(String role) {
        List<User> users = switch (role) {
            case "PENDING_MEMBER" -> userRepository.findAllByRole(UserRole.PENDING_MEMBER);
            case "MEMBER" -> userRepository.findAllByRole(UserRole.MEMBER);
            case "REJECTED_MEMBER" -> userRepository.findAllByRole(UserRole.REJECTED_MEMBER);
            case "EXPIRED" -> userRepository.findAllByRole(UserRole.EXPIRED);
            case "all" -> userRepository.findAll();
            default -> throw new IllegalArgumentException("지원하지 않는 role입니다: " + role);
        };
        return users.stream().map(this::toMemberResponse).toList();
    }

    private MemberResponse toMemberResponse(User user) {
        String departmentName = user.getTeamId() != null
                ? teamRepository.findById(user.getTeamId()).map(t -> t.getName()).orElse(null)
                : null;

        String position = user.getPositionId() != null
                ? positionRepository.findById(user.getPositionId()).map(p -> p.getName()).orElse(null)
                : null;

        String memberStatus = user.getStatusCode() != null
                ? userStatusCodeRepository.findById(user.getStatusCode()).map(s -> s.getName()).orElse(null)
                : null;

        LocalDate vcExpiryDate = user.getVcValidUntil();
        LocalDate vcIssuedDate = vcExpiryDate != null ? vcExpiryDate.minusMonths(6) : null;

        return MemberResponse.builder()
                .id(user.getUserId())
                .name(user.getName())
                .student_no(user.getStudentNo())
                .major(user.getMajor())
                .generation(user.getGeneration())
                .email(user.getEmail())
                .phone(user.getPhone())
                .team_id(user.getTeamId())
                .department_name(departmentName)
                .position_id(user.getPositionId())
                .position(position)
                .status_code(user.getStatusCode())
                .memberStatus(memberStatus)
                .role(user.getRole())
                .did(user.getDid())
                .club_joined_at(user.getClubJoinedAt())
                .vcIssuedDate(vcIssuedDate)
                .vcExpiryDate(vcExpiryDate)
                .build();
    }

    /**
     * 가입 수락: 사용자 role을 MEMBER로 변경
     */
    @Transactional
    public User approveUser(Long userId) {
        User user = findPendingUser(userId);
        user.setRole(UserRole.MEMBER);
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    /**
     * 가입 거절:
     * 1. 사용자 role을 REJECTED_USER로 변경
     * 2. unique 컬럼(studentNo, email, phone, did)에 _rejected_날짜 suffix 추가
     * (userId는 숫자형 PK 자동증가이므로 제외)
     * 예) 20231234 -> 20231234_rejected_260301
     */
    @Transactional
    public User rejectUser(RejectRequest request) {
        User user = findPendingUser(request.getUserId());

        log.info("가입 거절 - userId: {}, reason: {}", request.getUserId(), request.getReason());

        String suffix = "_rejected_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));

        user.setStudentNo(user.getStudentNo() + suffix);
        user.setEmail(user.getEmail() + suffix);
        user.setDid(user.getDid() + suffix);
        if (user.getPhone() != null) {
            user.setPhone(user.getPhone() + suffix);
        }

        user.setRole(UserRole.REJECTED_USER);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    private User findPendingUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다: " + userId));

        if (user.getRole() != UserRole.PENDING_MEMBER) {
            throw new IllegalStateException("가입 대기 상태가 아닌 사용자입니다. 현재 상태: " + user.getRole());
        }

        return user;
    }
}
