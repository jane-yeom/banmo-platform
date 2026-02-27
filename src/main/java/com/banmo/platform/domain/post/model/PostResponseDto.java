package com.banmo.platform.domain.post.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PostResponseDto {
    private Long postId;
    private String title;
    private String category;
    private String location;
    private Integer payAmount;
    private String payType;
    private LocalDateTime createdAt;
    private String writerNickname;
}
