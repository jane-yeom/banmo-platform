package com.banmo.platform.domain.chat.model;

import lombok.Data;

@Data
public class ChatMessageRequest {
    private Long roomId;
    private String message;
}
