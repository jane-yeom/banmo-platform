package com.banmo.platform.domain.post.service;

import com.banmo.platform.domain.member.mapper.MemberMapper;
import com.banmo.platform.domain.post.mapper.PostMapper;
import com.banmo.platform.domain.post.model.Post;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.model.PostRequestDto;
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
    public Long createPost(PostRequestDto request, Long writerId) {
        Post post = new Post();
        // 폼에서 입력받은 데이터 복사
        post.setWriterId(writerId);
        post.setCategory(request.getCategory());
        post.setInstrument(request.getInstrument());
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setLocation(request.getLocation());
        post.setPlace(request.getPlace());
        post.setActDate(request.getActDate());
        post.setActTime(request.getActTime());
        post.setPayAmount(request.getPayAmount());
        post.setPayType(request.getPayType());

        postMapper.savePost(post);
        return post.getPostId();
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
