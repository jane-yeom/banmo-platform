package com.banmo.platform.domain.post.model;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class PostRequestDto {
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
}