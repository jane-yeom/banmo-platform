package com.banmo.platform.domain.chat.service;

import com.banmo.platform.domain.chat.mapper.ChatMapper;
import com.banmo.platform.domain.chat.model.ChatMessageRequest;
import com.banmo.platform.domain.chat.model.ChatMessageResponse;
import com.banmo.platform.domain.chat.model.ChatRoomRequest;
import com.banmo.platform.domain.chat.model.ChatRoomResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatMapper chatMapper;

    @Transactional
    public Long getOrCreateRoom(ChatRoomRequest dto, Long buyerId) {
        // 1. 이미 방이 있는지 확인
        Long existingRoomId = chatMapper.findRoomId(dto.getPostId(), buyerId);
        if (existingRoomId != null) return existingRoomId;

        // 2. 방 생성
        chatMapper.insertRoom(dto.getPostId(), buyerId, dto.getSellerId());

        // 3. 생성된 방의 ID를 다시 가져와야 합니다!
        // Mybatis의 useGeneratedKeys를 안 썼다면 여기서 roomId가 null일 수 있습니다.
        return chatMapper.findRoomId(dto.getPostId(), buyerId);
    }

    public void saveMessage(ChatMessageRequest dto, Long senderId) {
        chatMapper.insertMessage(dto.getRoomId(), senderId, dto.getMessage());
    }

    public List<ChatMessageResponse> getMessages(Long roomId) {
        return chatMapper.findMessagesByRoomId(roomId);
    }

    public List<ChatRoomResponse> getUserRooms(Long userId) {
        return chatMapper.findRoomsByUserId(userId);
    }

    // 2. ChatService 안에 아래 메서드를 추가하세요.
    public ChatRoomResponse getRoomInfo(Long roomId) {
        return chatMapper.findChatRoomById(roomId);
    }
}
