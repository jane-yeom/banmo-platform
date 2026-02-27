package com.banmo.platform.domain.member.controller;

import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.service.MemberService;
import com.banmo.platform.domain.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
@Controller
@RequestMapping("/mypage")
@RequiredArgsConstructor
public class MyPageController {

    private final MemberService memberService;
    private final PostService postService;

    @GetMapping("/mypage")
    public String myPage(Principal principal, Model model) {
        Member member = memberService.findByEmail(principal.getName());
        model.addAttribute("member", member);

        // 사용자가 반주자인지에 따라 UI에서 "반주자 프로필 수정" 또는 "반주자 등록하기" 노출
        return "domain/member/mypage";
    }
}
