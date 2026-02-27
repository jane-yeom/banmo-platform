package com.banmo.platform.domain.chat.controller;

import com.banmo.platform.domain.chat.model.ChatMessageRequest;
import com.banmo.platform.domain.chat.model.ChatRoomRequest;
import com.banmo.platform.domain.chat.model.ChatRoomResponse;
import com.banmo.platform.domain.chat.service.ChatService;
import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.service.MemberService;
import com.banmo.platform.domain.post.model.PostDetailDto;
import com.banmo.platform.domain.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;
    private final MemberService memberService;
    private final PostService postService;

    @PostMapping("/chat/rooms")
    public String createRoom(@ModelAttribute ChatRoomRequest dto, Principal principal) {

        Member buyer = memberService.findByEmail(principal.getName());
        Long roomId = chatService.getOrCreateRoom(dto, buyer.getMemberId());

        return "redirect:/chat/rooms/" + roomId;
    }

    @GetMapping("/chat/rooms")
    public String chatList(Principal principal, Model model) {
        Member loginMember = memberService.findByEmail(principal.getName());

        // 내가 참여 중인 모든 채팅방 목록 조회
        List<ChatRoomResponse> rooms = chatService.getUserRooms(loginMember.getMemberId());

        model.addAttribute("rooms", rooms);
        return "domain/chat/list";
    }

    @GetMapping("/chat/rooms/{roomId}")
    public String chatDetail(@PathVariable Long roomId, Model model, Principal principal) {
        // 1. 로그인 체크
        if (principal == null) {
            System.out.println("로그인 정보가 없어 메인으로 리다이렉트합니다.");
            return "redirect:/login";
        }

        // 2. 현재 사용자 정보
        Member loginMember = memberService.findByEmail(principal.getName());

        // 3. 채팅방 정보 가져오기
        ChatRoomResponse roomInfo = chatService.getRoomInfo(roomId);
        if (roomInfo == null) {
            System.out.println(roomId + "번 채팅방 정보를 찾을 수 없습니다.");
            return "redirect:/chat/rooms"; // 목록으로 튕김
        }

        // 4. 게시글 정보 가져오기
        PostDetailDto post = postService.getPostDetail(roomInfo.getPostId());

        model.addAttribute("roomId", roomId);
        model.addAttribute("messages", chatService.getMessages(roomId));
        model.addAttribute("loginMemberId", loginMember.getMemberId());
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
