package com.banmo.platform.domain.member.controller;

import com.banmo.platform.domain.member.model.SignupRequestDto;
import com.banmo.platform.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/signup")
    public String signupForm() {
        return "domain/member/signup"; // 회원가입 페이지 이동
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute SignupRequestDto dto) {
        memberService.register(dto);
        return "redirect:/login"; // 가입 후 로그인 페이지로 이동
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "redirectURL", required = false) String redirectURL, Model model) {
        System.out.println("=== [STEP 1] 로그인 페이지 진입 ===");
        System.out.println("전달받은 redirectURL: " + redirectURL);

        model.addAttribute("redirectURL", redirectURL);
        return "domain/member/login";
    }
}
