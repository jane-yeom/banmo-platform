package com.banmo.platform.domain.member.controller;

import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.model.SignupRequestDto;
import com.banmo.platform.domain.member.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MemberController {
    private final Logger log = LoggerFactory.getLogger(getClass());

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
    // 1. 로그인 페이지로 이동 (사용자가 "채팅하기" 눌렀을 때 호출됨)
    @GetMapping("/login")
    public String loginForm(@RequestParam(defaultValue = "/") String redirectURL, Model model) {
        model.addAttribute("redirectURL", redirectURL);
        return "domain/member/login"; // 로그인 폼 HTML 경로
    }

    // 2. 실제 로그인 로직 처리 (로그인 버튼 눌렀을 때 호출됨)
    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam(defaultValue = "/") String redirectURL,
            HttpServletRequest request,
            Model model) {
        log.info("로그인 시도 - Email: {}, RedirectTarget: {}", email, redirectURL);
        Member loginMember = memberService.login(email, password);

        if (loginMember == null) {
            log.info("로그인 실패 - 다시 폼으로");
            model.addAttribute("loginError", "이메일 또는 비밀번호가 틀렸습니다.");
            model.addAttribute("redirectURL", redirectURL);
            return "domain/member/login";
        }

        HttpSession session = request.getSession();
        session.setAttribute("loginMember", loginMember);
        log.info("로그인 성공 - 리다이렉트 시작");
        return "redirect:" + redirectURL;
    }
}
