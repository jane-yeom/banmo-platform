package com.banmo.platform.domain.post.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PostResponseDto {
    private Long postId;
    private String title;
    private String category;
    private String instrument;
    private String location;
    private Integer payAmount;
    private String payType;
    private String status;
    private LocalDateTime createdAt;
    private String writerNickname; // Join으로 가져올 값
}