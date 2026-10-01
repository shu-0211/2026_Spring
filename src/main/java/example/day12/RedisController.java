package example.day12;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.val;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController  @RequestMapping ("/api/redis") @RequiredArgsConstructor 
public class RedisController {
    // [1] 레디스 조작 객체 (문자열 기반의 자료 레디스에 삽입/조회/수정/삭제)
    private final StringRedisTemplate stringRedisTemplate;

    // 1. 
    @GetMapping("/test1")
    public Map<String,Object> test1() {
        // [2] 레디스에 자료 삽입 , 
        stringRedisTemplate.opsForValue().set("유재석", "90");
        stringRedisTemplate.opsForValue().set("강호동", "100");
        stringRedisTemplate.opsForValue().set("신동엽", "70");

        // [3] 레디스에 자료 조회 , .keys("*") , 모든 자료들의 키 조회 , Set<String> 컬렉션으로 반환
        Set<String> keys = stringRedisTemplate.keys("*");
        Map<String,Object> map = new HashMap<>();

        for( String key : keys){
            String data = stringRedisTemplate.opsForValue().get(key);
            System.out.println(data);
            map.put(key, data);
        }

        return map;
    }  // end


    //******************************************** */
    // [1] 삽입
    private final ObjectMapper objectMapper = new ObjectMapper();
    @PostMapping("/member") //  { "mno" : "1" , "mid" : "qwe" , "mpwd" : "1234", "mname" :"유재석","role":"user"}
    public boolean save(@RequestBody MemberDto memberDto) throws JsonProcessingException {
        // 1. 중복 없는 key 구성 ( 예] 도메인명 : 식별키 )
        String key = "member:"+memberDto.getMno();  // 예 ] member:3

        // 2. 문자열 템플릿에 DTO/자바객체 대입 , DTO -> 문자열 (직렬화) , 문자열 -> DTO (역직렬화)
        String str = objectMapper.writeValueAsString(memberDto); // dto -> String 직렬화

        // 3. 레디스에 저장 
        stringRedisTemplate.opsForValue().set(key, str);
        return true;
    } // 저장 


    // [2] 전체 조회 
    @GetMapping("/member")
    public List<MemberDto> findAll() throws JsonMappingException, JsonProcessingException{
        // 1. 특정 패턴의 key  조회 , member:* , member로 시작하는 모든 키 조회 
        Set<String> keys  = stringRedisTemplate.keys("member:*");

        // 2. 모든 키 반복 하여 하나씩 키에 대응하는 dto(값) 호출
        List<MemberDto> list = new ArrayList<>();
        for(String key : keys){
            String value = stringRedisTemplate.opsForValue().get(key);

            // 3. 역직렬화 , 문자열 -> 자바객체 
            // objectMapper.readValue ( 값 , 타입명.class )  ;  , 예외 발생해서 처래해줘야됨.
            MemberDto memberDto = objectMapper.readValue(value, MemberDto.class);
            
            // 리스트에 담기 
            list .add(memberDto);
        }
        return list;
    } // 전체조회 end 
    

    // [3] 개별조회   // http://localhost:8080/api/redis/member/find?mno=1
    @GetMapping("/member/find")
    public MemberDto finDto(@RequestParam(name = "mno") Long mno) throws JsonMappingException, JsonProcessingException {
        // 1. 조회할 mno 매개변수로 받는다. 
        // 2. 레디스에서 특정 mno의 키 조회 
        String findkey = "member:"+mno;
        String value = stringRedisTemplate.opsForValue().get(findkey);
        if(value==null) return null;

        // 3. 역직렬화 : string -> 자바객체(dto/map/list 등등)
        MemberDto memberDto = objectMapper.readValue(value,MemberDto.class);
        return memberDto;
    } // 개별조회 end

    // [4] 삭제
    @DeleteMapping ("/member")
    public boolean delete(@RequestParam (name = "mno")Long mno){
        // 1. 삭제할 mno매개변수로 받는다. 
        String deleteKey = "member:"+mno;   // 2. 삭제할 key 조합하여 삭제한다. 
        boolean result = stringRedisTemplate.delete(deleteKey);     // .delete(삭제할 키)
        return result;
    }

    // [5] 수정
    @PutMapping("/member")
    public boolean update(@RequestBody MemberDto memberDto) throws JsonProcessingException {
        // 1. 수정할 자료들을 dto로 받는다 . // 2. 수정할 key 조합하여 수정한다. 
        String updateKey = "member:"+memberDto.getMno();
        if(updateKey == null )return false;

        // 3. 동일한 키로 입력받은 dto  직렬화 저장
        String value = objectMapper.writeValueAsString(memberDto);  // dto -> 문자열 
        stringRedisTemplate.opsForValue().set(updateKey, value);
        return true;
    }
    
    
    
}
