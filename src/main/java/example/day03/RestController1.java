package example.day03;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import lombok.Data;


// 
@Component   // [미니프로젝트2 싱글톤 대신] 스프링 컨테이너에 해당 클래스의 객체 (빈) 등록
@Controller // [ 서블릿 대신 ] HTTP 통신을 지원하는 서블릿 제공/ 컨트롤+클릭하면 @Component가 내장되어있음. 
public class RestController1 {
    // 1. http://localhost:8080
    @GetMapping(value = "/day03/task1")  // HTTP 요청 url 매핑/연결
    @ResponseBody // HTTP 응답 : application/json으로 타입 반환
    public int task1(){
        System.out.println("RestController1.task1()"); // soutm+엔터 : 현재 메소드명
        return 10;    // content-Type : application/json    
    }

    @GetMapping("/day03/task2")
    @ResponseBody
    public String task() {
        System.out.println("RestController1.task()");
        return "안녕하세요";    // content-Type : jtext/plain
    }

    // 3. 
    @GetMapping("/day03/task3")
    @ResponseBody
    public Map<String,Object> task3(){
    Map<String,Object>map  = new HashMap<>(); // map컬렉션 프레임워크 [] { key : value } , { key : value } ]     
    map.put("유재석",100);
    map.put("강호동",90);
    return map;     // content-Type : json
    }  

    // 4. dto
    @GetMapping("/day03/task4")
    @ResponseBody
    public ExamDto task4Dt() {
        ExamDto dto = new ExamDto(); dto.setName("유재석"); dto.setAge(10);
        return dto;   // content-Type : application/json
    }   
}

@Data // 롬복
class ExamDto{ String name; int age;}
/*
    @ResponseBody 란? 자바의 반환 타입 --> HTTP content-type 변환하여 동일하게 사용/직렬화
    - String : text/plain ; 
    - 그외 : application/json
*/
