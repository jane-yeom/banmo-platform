package com.banmo.platform.domain.post.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Post {
    private Long postId;
    private Long writerId;
    private String category;
    private String title;
    private String content;
    private String location;
    private Integer payAmount;
    private String payType;
    private String status;
    private Integer viewCount;
    private LocalDateTime createdAt;

    // UI 출력을 위한 가공 데이터 (Join 결과 등)
    private String writerNickname;
    private String timeAgo;
}
