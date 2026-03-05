package com.banmo.platform.domain.post.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class PostDetailDto {
    // 1. 게시글 핵심 정보
    private Long postId;
    private Long writerId;
    private String category;
    private String instrument;
    private String title;
    private String content;
    private String location;
    private String place;
    private LocalDate actDate;
    private LocalTime actTime;
    private Integer payAmount;
    private String payType;
    private String status;
    private Integer viewCount;
    private LocalDateTime createdAt;
    private String timeAgo;

    // 2. 작성자 기본 정보 (Member JOIN)
    private String writerNickname;
    private Integer writerTrustScore;
    private String profileImgUrl;
    private boolean writerIsArtist;

    // 3. 반주자 상세 정보 (ArtistDetail LEFT JOIN)
    private String education;
    private String careerYears;
    private String introduction;

    // 음표 타이틀 계산
    public String getWriterNoteTitle() {
        if (writerTrustScore == null) return "시작하는 연주자";
        if (writerTrustScore < 50) return "연습 중인 연주자";
        if (writerTrustScore < 150) return "안정적인 템포";
        if (writerTrustScore < 400) return "풍부한 표현력";
        if (writerTrustScore < 800) return "화려한 테크닉";
        return "완성된 마에스트로";
    }

    // 음표 이미지 파일명 계산
    public String getWriterNoteGrade() {
        if (writerTrustScore == null || writerTrustScore < 50) return "sixteenth";
        if (writerTrustScore < 150) return "eighth";
        if (writerTrustScore < 400) return "quarter";
        if (writerTrustScore < 800) return "half";
        return "whole";
    }
}