package example.SpringPr.practice1.controller;


import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//  Component  // 스프링 컨테이너 빈 (객체) 등록
// @Controller // HTTP 서블릿 + @Component
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@ResponseBody
@RequestMapping("/test")
public class Controller {
    // [1] POST    // http://localhost:8080/test
    @PostMapping("")  //  상위클래스에 이미 공통 url 정의됨.
    public boolean testWrite(@RequestBody Testdto testdto) {
        System.out.println("Controller.testWrite()");
        return true;
    }
    


    // [2] Get    // http://localhost:8080/test
    @GetMapping("")
    public ArrayList<Testdto> testPrint() {
        System.out.println("Controller.testPrint()");
        ArrayList<Testdto> list = new ArrayList<>();
        return list;
    }
    
    


    // [3] GET   /test/detail
    @GetMapping("/detail")   //  get매핑은 바디로 보낼수가 없어서 쿼리스트릴으로 보내던지 경로로 값을 보내야됨. 
    public Testdto testDetail(@RequestParam int no) {
        System.out.println("Controller.testDetail()");
        Testdto testdto = new Testdto(1,"내용","작성자1");
        return testdto;
    }
    


    // [4] Get    /test
    @DeleteMapping("")
    public boolean testDelete(@RequestParam int no){
        System.out.println("Controller.testDelete()");
        return true;
    }
    


    // [5] PUT     /test
    @PutMapping("/{id}/{content}/{writer}")
    public boolean putMethodName(@PathVariable int id , String content , String writer) {
        System.out.println("Controller.putMethodName()");
        
        return true;
    }
}


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class Testdto {
    private Integer no;
    private String content;
    private String writer;
}

/*
    - int : 기본타입 +- 21억저장
    - Integer : 참조타입( int 래퍼클래스 ) + null(없다 뜻) 저장
    주의할점 ; HTTP 파싱하는 경우에 int에는 NULL저장 불가능
    권장 ! : 기본타입 대신에 래퍼 타입 사용하자 
*/
