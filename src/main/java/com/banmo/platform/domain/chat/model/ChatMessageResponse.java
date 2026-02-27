package com.banmo.platform.domain.chat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessageResponse {
    private Long messageId;
    private Long roomId;
    private Long senderId;
    private String senderNickname; // 화면에 "상대방 이름"을 띄우기 위함
    private String message;
    private LocalDateTime sendAt;
    private boolean isRead;

    // 추가: 보낸 시간이 오늘이면 시간만, 어제 이전이면 날짜까지 보여주는 포맷 로직을 넣어도 좋습니다.
}
