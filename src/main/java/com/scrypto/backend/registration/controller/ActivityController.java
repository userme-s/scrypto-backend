package com.scrypto.backend.registration.controller;

import com.scrypto.backend.registration.dto.AttendanceRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    @GetMapping("/mileage/{studentId}")
    public String getMileage(@PathVariable String studentId) {
        // DB연결 전에는 마일리지 1000점
        return "학번 " + studentId + "님의 현재 마일리지는 1000점입니다.";
    }

    @PostMapping("/attendance")
    public String recordAttendance(@RequestBody AttendanceRequest request) {
        Map<String, Object> subject = request.getCredentialSubject();

        if (subject == null) {
            return "오류: 자격증명(VC) 데이터가 없습니다.";
        }

        // VC 데이터 내의 clubName 추출
        String clubName = (String) subject.get("clubName");

        if ("S-CRYPTO".equals(clubName)) {
            System.out.println("인증 성공: " + subject.get("id")); // 서버 콘솔 출력
            return "학번 " + request.getStudentId() + "님, S-CRYPTO 정회원 인증 성공! 10점이 적립되었습니다.";
        } else {
            return "인증 실패: S-CRYPTO 소속이 아닙니다.";
        }
    }
}