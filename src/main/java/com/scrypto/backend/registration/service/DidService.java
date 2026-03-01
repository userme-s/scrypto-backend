package com.scrypto.backend.service;

import com.scrypto.backend.dto.DidRegistrationRequest;
import com.scrypto.backend.dto.DuplicateCheckResponse;
import com.scrypto.backend.entity.DidDocument;
import com.scrypto.backend.entity.User;
import com.scrypto.backend.enums.UserRole;
import com.scrypto.backend.repository.DidDocumentRepository;
import com.scrypto.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DidService {

    private final DidDocumentRepository didDocumentRepository;
    private final UserRepository userRepository;

    /**
     * DID 회원가입 처리
     * 1. 학번 중복 확인 (REJECTED_USER 제외)
     * 2. DID 중복 확인
     * 3. 사용자 정보를 PENDING_MEMBER 상태로 저장
     * 4. DID 문서 저장
     */
    @Transactional
    public void signUp(DidRegistrationRequest request) {
        // 학번 중복 확인 (REJECTED_USER는 학번이 변형되므로 제외)
        if (userRepository.existsByStudentNoAndRoleNot(request.getStudentNo(), UserRole.REJECTED_USER)) {
            throw new IllegalArgumentException("이미 가입 신청된 학번입니다: " + request.getStudentNo());
        }

        // DID 중복 확인
        if (didDocumentRepository.existsByDid(request.getDid())) {
            throw new IllegalArgumentException("이미 등록된 DID입니다: " + request.getDid());
        }

        // 사용자 정보 저장 (PENDING_MEMBER)
        User user = new User();
        user.setStudentNo(request.getStudentNo());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setMajor(request.getMajor());
        user.setGeneration(request.getGeneration());
        user.setTeamId(request.getTeam_id());
        user.setPositionId(request.getPosition_id());
        user.setDid(request.getDid());

        Integer positionId = request.getPosition_id();
        UserRole role = (positionId != null && (positionId == 1 || positionId == 2))
                ? UserRole.ADMIN
                : UserRole.PENDING_MEMBER;
        user.setRole(role);
        userRepository.save(user);

        // DID 문서 저장
        DidDocument didDocument = new DidDocument();
        didDocument.setDid(request.getDid());
        didDocument.setDocumentJson(request.getDocumentJson());
        didDocumentRepository.save(didDocument);
    }

    /**
     * 회원가입 중복 확인 (email, phone, did)
     * true = 중복 있음, false = 사용 가능
     */
    @Transactional(readOnly = true)
    public DuplicateCheckResponse checkDuplicate(String email, String phone, String did) {
        boolean emailDuplicated = userRepository.existsByEmail(email);
        boolean phoneDuplicated = phone != null && userRepository.existsByPhone(phone);
        boolean didDuplicated   = didDocumentRepository.existsByDid(did);

        return new DuplicateCheckResponse(emailDuplicated, phoneDuplicated, didDuplicated);
    }
}
