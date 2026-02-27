package com.banmo.platform.domain.post.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostDetailDto {
    private Long postId;
    private Long writerId;
    private String category;
    private String instrument;
    private String title;
    private String content;
    private String location;
    private String place;
    private String actDate;
    private String actTime;
    private Integer payAmount;
    private String payType;
    private String status;
    private Integer viewCount;
    private LocalDateTime createdAt;

    private String timeAgo;

    // 작성자 관련 정보
    private String writerNickname;
    private Integer writerTrustScore;
    private boolean writerIsArtist;

    // 음표 타이틀 계산 로직
    public String getWriterNoteTitle() {
        if (writerTrustScore == null) return "시작하는 연주자";
        if (writerTrustScore < 50) return "연습 중인 연주자";
        if (writerTrustScore < 150) return "안정적인 템포";
        if (writerTrustScore < 400) return "풍부한 표현력";
        if (writerTrustScore < 800) return "화려한 테크닉";
        return "완성된 마에스트로";
    }

    // 음표 이미지 파일명 계산 로직
    public String getWriterNoteGrade() {
        if (writerTrustScore == null || writerTrustScore < 50) return "sixteenth";
        if (writerTrustScore < 150) return "eighth";
        if (writerTrustScore < 400) return "quarter";
        if (writerTrustScore < 800) return "half";
        return "whole";
    }
}