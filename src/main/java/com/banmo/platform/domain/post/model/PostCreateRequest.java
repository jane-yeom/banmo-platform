package com.banmo.platform.domain.post.model;

import lombok.Data;

@Data
public class PostCreateRequest {
    private String title;          // 제목
    private String category;       // 구인/구직 구분
    private String location;       // 지역 (서울, 경기 등)
    private String place;          // 상세 장소
    private String instrument;     // 필요 악기
    private String date;           // 날짜
    private String time;           // 시간
    private String pay;            // 페이
    private String content;        // 상세 내용
}
