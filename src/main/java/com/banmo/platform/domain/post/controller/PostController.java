package com.banmo.platform.domain.post.controller;

import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.service.MemberService;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.model.PostRequestDto;
import com.banmo.platform.domain.post.model.PostResponseDto;
import com.banmo.platform.domain.post.service.PostService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final MemberService memberService;

    /**
     * [STEP 1] 메인 페이지 (/)
     * 세션에서 loginMember를 직접 꺼내어 로그인 여부를 판단합니다.
     */
    @GetMapping("/")
    public String index(@SessionAttribute(name = "loginMember", required = false) Member loginMember, Model model) {
        List<PostResponseDto> posts = postService.findAll();
        model.addAttribute("posts", posts);
        model.addAttribute("loginMember", loginMember); // 화면 레이아웃에서 사용
        return "domain/post/index";
    }

    /**
     * [STEP 2] 공고 작성 페이지 호출 (GET /posts/new)
     * 알럿 확인 후 이동 시 발생하는 405 에러를 막아주는 핵심 메서드입니다.
     */
    @GetMapping("/posts/new") // <-- 이 주소로 들어오는 GET 요청을 허용함
    public String createForm(Model model,
                             @SessionAttribute(name = "loginMember", required = false) Member loginMember) {

        // 로그인이 안 되어 있으면 로그인 페이지로 튕김
        if (loginMember == null) {
            return "redirect:/login?redirectURL=/posts/new";
        }

        // 로그인이 되어 있으면 작성 폼을 보여줌
        model.addAttribute("postRequestDto", new PostRequestDto());
        return "domain/post/create"; // 파일명이 create.html 인 경우
    }

    /**
     * [STEP 3] 공고 실제 저장 (POST /posts/new)
     * 작성 완료 후 '게시하기' 버튼을 눌렀을 때 실행됩니다.
     */
    @PostMapping("/posts/new")
    public String savePost(@ModelAttribute PostRequestDto requestDto,
                           @SessionAttribute(name = "loginMember", required = false) Member loginMember) {
        if (loginMember == null) return "redirect:/login";

        // 저장 로직 (postId 반환받음)
        Long postId = postService.createPost(requestDto, loginMember.getMemberId());

        // 상세 페이지로 이동
        return "redirect:/posts/" + postId;
    }
    /**
     * [STEP 4] 공고 상세 페이지 (GET /posts/{postId})
     */
    @GetMapping("/posts/{postId}")
    public String detail(@PathVariable("postId") Long postId,
                         HttpServletRequest request, // 세션을 가져오기 위해 추가
                         Model model) {

        log.info("=== 상세 페이지 GET 요청 확인: 게시글 번호 {} ===", postId);

        // 1. DB에서 게시글 조회
        PostDetailDto postDetail = postService.getPostDetail(postId);
        if (postDetail == null) {
            log.warn("{}번 글이 DB에 없습니다.", postId);
            return "redirect:/";
        }

        // 2. [추가] 세션에서 로그인 정보 체크
        HttpSession session = request.getSession(false); // 기존 세션이 없으면 null 반환
        if (session != null && session.getAttribute("loginMember") != null) {
            model.addAttribute("loginMember", session.getAttribute("loginMember"));
        }

        // 3. 데이터 전달
        model.addAttribute("post", postDetail);

        return "domain/post/detail";
    }
}