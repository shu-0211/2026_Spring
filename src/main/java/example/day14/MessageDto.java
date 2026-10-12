package example.day14;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor @Data @Builder
public class MessageDto {
    private String type;    // 메시지 형식, TaLk 메시지 / ENTER 접속
    private String roomId;  // 방번호
    private String sender;  // 보낸사람
    private String content; // 보낸 내용
    private String data;    // 보낸 시간 
}
