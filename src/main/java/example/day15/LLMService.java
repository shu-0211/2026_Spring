package example.day15;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;


@Service @RequiredArgsConstructor
public class LLMService {
    
    @Value ("${api.gemini-key}")
    public String geminiApiKey;
    // 2. api 호출 라이브 라리 
    private final WebClient webClient = WebClient.builder().build();
    // 3. 직렬화 라이브러리 
    private ObjectMapper objectMapper = new ObjectMapper(); 


    // 1. 
    public String LLMCall(String prompt ){
        // 1) 프롬프트 구성
        Map<String,Object> requestbody = Map.of("contents" , List.of(Map.of("parts" , 
                        List.of(Map.of("text" , prompt)) ) ) ) ;

        // 2) WebClient 이용하여 LLM API 모델 호출
        Map<String,Object> response = webClient.post()
                                    // https://generativelanguage.googleapis.com/v1beta/모델명
                                    .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent?key={key}", geminiApiKey)
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .bodyValue(requestbody)
                                    .retrieve().bodyToMono(Map.class)
                                    .block();
        System.out.println(response);

        // 응답자료에서 text 속성값만 추출
        JsonNode root = objectMapper.valueToTree(response);     // map -> json
        JsonNode textNode = root.at("/candidates/0/content/parts/0/text");

        return textNode.asText(); // 응답 본문만가져옴
    }

    public String chat1(String prompt){
        return LLMCall(prompt);
    }
    
    // 3. 데이터베이스내 자료 + 프롬프트 조합 
    private final DeliveryLogRepository deliveryLogRepository;

    public String chat2(){
        List<DeliveryLog> logList = deliveryLogRepository.findAll();    // 1) 로그 엔티티 모두 꺼내기 
        try {
            String jsonContext = objectMapper.writeValueAsString(logList);      //  2)엔티티 -> json  변환

            // 3. 프롬프트 작성.
            // String """ 문자열 """
            String prompt = """
                    배송 및 반품 로그 데이터이며 데이터들을 분석하여 아래와 같이 보고서 작성하기 
                    1. 배송 일수가 길거나 반품률이 높은 지점 식별 
                    2. 파손, 배송 지연, 단순변심 등 반품 패턴 분석
                    3. 배송사 별로 배송 통계(개수, 평균, 반품비율)
                    """ + jsonContext;        // 프롬프트 + DB자료 
            return LLMCall(prompt);
        } catch (JsonProcessingException e) {System.out.println(e);}  
        return null;  
    }

    // 3. 프롬프트 연결 (질문 -> 답 -> 질문 -> 답 -> 질문 -> 답)
    public String chat3(String topic){
        // 1. 프롬프트1 작성 , // String.format("문자열 형식문자1 문자열 " , 값1);
        String prompt1 = String.format()
    }


}
