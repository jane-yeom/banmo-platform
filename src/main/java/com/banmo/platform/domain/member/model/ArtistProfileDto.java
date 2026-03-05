package com.banmo.platform.domain.member.model;

import lombok.Data;

@Data
public class ArtistProfileDto {
    // Member 테이블 정보
    private Long memberId;
    private String name;
    private String email;
    private String nickname;

    // ArtistDetail 테이블 정보 (반주자 상세)
    private String major;         // 전공
    private String education;     // 학력
    private String careerYears;   // 경력
    private String introduction;  // 소개
    private String location;      // 희망 지역
    private boolean hasCar;       // 자차 여부
    private String preferredPay;  // 희망 페이
    private String availableTime; // 근무 가능 시간
}
