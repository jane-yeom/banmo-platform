package com.banmo.platform.domain.chat.mapper;

import com.banmo.platform.domain.chat.model.ChatMessageResponse;
import com.banmo.platform.domain.chat.model.ChatRoomResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ChatMapper {
    Long findRoomId(@Param("postId") Long postId, @Param("buyerId") Long buyerId);
    void insertRoom(@Param("postId") Long postId, @Param("buyerId") Long buyerId, @Param("sellerId") Long sellerId);
    void insertMessage(@Param("roomId") Long roomId, @Param("senderId") Long senderId, @Param("message") String message);
    List<ChatMessageResponse> findMessagesByRoomId(@Param("roomId") Long roomId);
    List<ChatRoomResponse> findRoomsByUserId(@Param("userId") Long userId);
    ChatRoomResponse findChatRoomById(@Param("roomId") Long roomId);
}