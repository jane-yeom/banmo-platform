package com.banmo.platform.domain.post.controller;

import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.service.MemberService;
import com.banmo.platform.domain.post.model.PostCreateRequest;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.model.PostResponseDto;
import com.banmo.platform.domain.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;
    private final MemberService memberService;

    @GetMapping("/")
    public String index(Principal principal, Model model) {
        System.out.println("=== [STEP 3] 메인 페이지(/) 컨트롤러 도착 ===");
        List<PostResponseDto> posts = postService.findAll();
        model.addAttribute("posts", posts);

        if (principal != null) {
            Member loginMember = memberService.findByEmail(principal.getName());
            model.addAttribute("loginMember", loginMember);
        }

        return "domain/post/index";
    }

    @GetMapping("/posts")
    public String posts(
                         @RequestParam(required = false) String category,
                         @RequestParam(required = false) String location,
                         Model model) {

        List<PostResponseDto> posts = postService.findAll();
        model.addAttribute("posts", posts);
        model.addAttribute("selectedCategory", category);

        return "domain/post/index";
    }

    @GetMapping("/posts/new")
    public String createForm(Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login?redirectURL=/posts/new";
        }

        // 로그 정보가 필요한 경우
        Member loginMember = memberService.findByEmail(principal.getName());
        model.addAttribute("loginMember", loginMember);

        return "domain/post/create"; // src/main/resources/templates/domain/post/create.html
    }

    @PostMapping("/posts/new")
    public String createPost(@ModelAttribute PostCreateRequest dto, Principal principal) {
        // 1. 현재 로그인한 사용자 이메일로 작성자 정보 확인
        String email = principal.getName();

        // 2. 서비스 호출하여 게시글 저장
        postService.savePost(dto, email);

        return "redirect:/"; // 저장 후 메인으로 리다이렉트
    }

    @GetMapping("/posts/{postId}")
    public String postDetail(@PathVariable Long postId, Principal principal, Model model) { // 1. Principal 추가
        PostDetailDto postDetail = postService.findById(postId);

        if (postDetail == null) {
            return "redirect:/";
        }

        model.addAttribute("post", postDetail);

        // 2. 로그인 여부 확인 로직 추가
        if (principal != null) {
            // 우리 약속대로 "model" 대신 "dto" 등을 쓰지 않고
            // 서비스에서 가져온 객체를 담습니다.
            Member loginMember = memberService.findByEmail(principal.getName());
            model.addAttribute("loginMember", loginMember);
            System.out.println("=== 상세페이지: 로그인 확인됨 (" + loginMember.getNickname() + ") ===");
        } else {
            System.out.println("=== 상세페이지: 비로그인 상태 ===");
            model.addAttribute("loginMember", null);
        }

        return "domain/post/detail";
    }
}
