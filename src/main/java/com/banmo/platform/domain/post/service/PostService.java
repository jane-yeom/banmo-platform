package com.banmo.platform.domain.post.service;

import com.banmo.platform.domain.member.mapper.MemberMapper;
import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.post.mapper.PostMapper;
import com.banmo.platform.domain.post.model.PostCreateRequest;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.model.PostResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostMapper postMapper;
    private final MemberMapper memberMapper;

    public List<PostResponseDto> findAll() {
        return postMapper.findAll();
    }

    @Transactional
    public void savePost(PostCreateRequest dto, String email) {
        // 1. 작성자(Member) ID 조회
        Member writer = memberMapper.findByEmail(email);

        // 2. DTO를 Entity/Map으로 변환하여 매퍼 전달
        postMapper.insertPost(dto, writer.getMemberId());
    }

    public PostDetailDto getPostDetail(Long id) {
        PostDetailDto detail = postMapper.getPostDetail(id);
        if (detail != null) {
            detail.setTimeAgo(calculateTimeAgo(detail.getCreatedAt()));
        }
        return detail;
    }

    public void increaseViewCount(Long id) {
        postMapper.updateViewCount(id);
    }

    private String calculateTimeAgo(LocalDateTime createdAt) {
        Duration duration = Duration.between(createdAt, LocalDateTime.now());
        long hours = duration.toHours();
        if (hours < 1) return duration.toMinutes() + "분 전";
        if (hours < 24) return hours + "시간 전";
        return duration.toDays() + "일 전";
    }

    public PostDetailDto findById(Long postId) {
        return postMapper.findById(postId);
    }

}
