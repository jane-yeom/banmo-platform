package com.banmo.platform.domain.chat.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatRoomResponse {
    private Long roomId;
    private Long postId;
    private String postTitle;      // 어떤 게시글에 대한 채팅인지
    private String opponentNickname; // 상대방 이름
    private String lastMessage;    // 마지막 대화 내용
    private LocalDateTime lastSentAt; // 마지막 대화 시간
    private String opponentNoteGrade; // 상대방 음표 등급 (신뢰도 표시용)
}
