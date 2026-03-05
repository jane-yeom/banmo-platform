package com.banmo.platform.domain.post.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class Post {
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
    private String status; // RECRUITING, COMPLETED
    private LocalDateTime createdAt;
}