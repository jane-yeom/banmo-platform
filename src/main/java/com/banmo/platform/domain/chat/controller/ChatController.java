package com.banmo.platform.domain.chat.controller;

import com.banmo.platform.domain.chat.model.ChatMessageRequest;
import com.banmo.platform.domain.chat.model.ChatRoomRequest;
import com.banmo.platform.domain.chat.model.ChatRoomResponse;
import com.banmo.platform.domain.chat.service.ChatService;
import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.service.MemberService;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.service.PostService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;
    private final MemberService memberService;
    private final PostService postService;

    @PostMapping("/chat/rooms")
    public String createRoom(@ModelAttribute ChatRoomRequest dto, HttpServletRequest request) {
        // 1. 세션에서 멤버 객체 바로 꺼내기
        HttpSession session = request.getSession(false);
        Member buyer = (session != null) ? (Member) session.getAttribute("loginMember") : null;

        if (buyer == null) {
            return "redirect:/login"; // 세션 없으면 로그인으로
        }

        Long roomId = chatService.getOrCreateRoom(dto, buyer.getMemberId());
        return "redirect:/chat/rooms/" + roomId;
    }

    @GetMapping("/chat/rooms")
    public String chatList(@SessionAttribute(name = "loginMember", required = false) Member loginMember,
                           Model model) {
        if (loginMember == null) {
            return "redirect:/login";
        }

        // 2. 내가 참여 중인 모든 채팅방 목록 조회
        List<ChatRoomResponse> rooms = chatService.getUserRooms(loginMember.getMemberId());

        model.addAttribute("rooms", rooms);
        model.addAttribute("loginMember", loginMember); // 뷰에서 필요할 수 있으니 추가
        return "domain/chat/list";
    }

    @GetMapping("/chat/rooms/{roomId}")
    public String chatDetail(@PathVariable Long roomId,
                             HttpServletRequest request, // 세션을 위해 추가
                             Model model) {

        // 1. 세션에서 직접 로그인 정보 꺼내기
        HttpSession session = request.getSession(false);
        Member loginMember = (session != null) ? (Member) session.getAttribute("loginMember") : null;

        // 2. 로그인 체크 (시큐리티 대신 수동 체크)
        if (loginMember == null) {

            return "redirect:/login";
        }

        // 3. 채팅방 정보 가져오기
        ChatRoomResponse roomInfo = chatService.getRoomInfo(roomId);
        if (roomInfo == null) {
            return "redirect:/chat/rooms";
        }

        // 4. 게시글 정보 가져오기
        PostDetailDto post = postService.getPostDetail(roomInfo.getPostId());

        model.addAttribute("roomId", roomId);
        model.addAttribute("messages", chatService.getMessages(roomId));
        model.addAttribute("loginMember", loginMember); // 자바스크립트가 인식할 이름
        model.addAttribute("post", post);

        return "domain/chat/detail";
    }

    @PostMapping("/chat/messages")
    public String sendMessage(@ModelAttribute ChatMessageRequest dto, Principal principal) {
        if (principal == null) {
            return "redirect:/login"; // 로그인 안 했으면 로그인 페이지로 튕기기
        }

        Member sender = memberService.findByEmail(principal.getName());
        chatService.saveMessage(dto, sender.getMemberId());

        return "redirect:/chat/rooms/" + dto.getRoomId();
    }
}
