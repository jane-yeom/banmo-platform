package com.banmo.platform.domain.post.mapper;

import com.banmo.platform.domain.post.model.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PostMapper {
    List<PostResponseDto> findAll();

    void savePost(Post post);

    // 상세 조회
    PostDetailDto getPostDetail(@Param("id") Long id);

    // 조회수 1 증가
    void updateViewCount(@Param("id") Long id);

    List<PostResponseDto> findByWriterId(@Param("writerId") Long writerId);

    void insertPost(@Param("dto") PostCreateRequest dto, @Param("writerId") Long writerId);

    PostDetailDto findPostDetailById(@Param("postId") Long postId);

    PostDetailDto findById(@Param("postId") Long postId);
}
