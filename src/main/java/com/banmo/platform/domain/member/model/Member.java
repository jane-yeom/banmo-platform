package com.banmo.platform.domain.member.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Member {
    private Long memberId;
    private String email;
    private String password;
    private String nickname;
    private String phone;
    private String role;
    private String profileImgUrl;
    private Integer trustScore;
    private boolean isArtist;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 점수에 따른 음표 등급 (Thymeleaf에서 호출)
    public String getNoteGrade() {
        if (trustScore < 50) return "sixteenth";  // 16분음표 (시작)
        if (trustScore < 150) return "eighth";    // 8분음표
        if (trustScore < 400) return "quarter";   // 4분음표
        if (trustScore < 800) return "half";      // 2분음표
        return "whole";                           // 온음표 (마스터)
    }

    // 칭호 로직
    public String getNoteTitle() {
        if (trustScore < 50) return "경쾌한 스타카토";
        if (trustScore < 150) return "리듬감 있는 메조포르테";
        if (trustScore < 400) return "안정적인 템포";
        if (trustScore < 800) return "깊이 있는 울림";
        return "완벽한 하모니";
    }
}
