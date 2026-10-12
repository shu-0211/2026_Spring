package example.day14;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

// @Component
// @SpringBootApplication
@Configuration  // 스프링 컨테이너(설정클래스) 빈 등록
// 1. 
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{

    // 인터페이스 주 역할 : 추상메소드(구현안됨)들을 가지고 있는 타입 , 
    // 2. 
    @Override // 오버라이딩 : 상속이면 메소드 재정의 , 인터페이스면 추상메소드 구현
    public void configureMessageBroker(MessageBrokerRegistry registry){
        // 2-1 : 구독(양방향 연결) 요청하는 방법/주소 정의 
        // registry.enableSimpleBroker("/구독주소");
        registry.enableSimpleBroker("/sub");
        // 2-2 : 구독(양방향 연결)된 상태에서 메시지 주고받는 방법 /주소 / 엔드포인트 등록
        registry.setApplicationDestinationPrefixes("/pub");
    } // end

    // 3. 
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws-chat")                                   // 소켓주소
                                .setAllowedOriginPatterns("*"); // 모든 도메인 허용

    }
}


/*
    HTTP : 단방향통신, 무상태, 클라이언트 요청 1개당 응답 1개
        - CRUD
    WebSocket : 양방향 통신, 상태유지 , 한번 연결 후 연결된 상태에서 양방향 통신 
        - 실시간 통신 (채팅, 알림)
        - STOMP (브로커)

    1. 설치 : implementation 'org.springframework.boot:spring-boot-starter-websocket'
    2. 브로커 설정 클래스 
        - 구독 주소 : ws://localhost:8080/sub           , 특정 방/경로 구독
        - 발행 주소 : ws://localhost:8080/pub           , 특정 방/경로 메세지 전송
        - 소켓 주소 : ws://localhost:8080/ws-chat       , 벡엔드 프론트 연결 
    
*/