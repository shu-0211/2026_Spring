package example.SpringPr.scr;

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




@RestController  @RequiredArgsConstructor 
public class RedisController {
    // [1] 레디스 조작 객체 (문자열 기반의 자료 레디스에 삽입/조회/수정/삭제)
    private final StringRedisTemplate stringRedisTemplate;

    // 키값 저장을 위한 변수 
    public static int  count = 1;

    // [1] 등록
    @GetMapping("api/redis/add")
    public String redissave(@RequestParam(name = "data") String data) {
            // key 구성
            String key = "data:"+count;
            count++;

            stringRedisTemplate.opsForValue().set(key, data);

            if(stringRedisTemplate.opsForValue().get(key) == null){
                return "레디스저장실패";
            }

            return "레디스저장성공";
    }

    // [2] 전체조회 
    @GetMapping ("api/redis/all")
    public List<String> redisfindall(){
        // 1. 특정 패턴의 key 조회 
        Set<String> keys = stringRedisTemplate.keys("data:*");
        List<String> list = new ArrayList<>();
        for(String key : keys){
            String value = stringRedisTemplate.opsForValue().get(key);

            // 역직렬화 , 문자열 -> 자바 객체
            // 여기서는 안함. 
            list.add(value);
        }
        return list;
    } // 전체 조회 end
}
