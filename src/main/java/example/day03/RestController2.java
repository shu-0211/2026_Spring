package example.day03;

import example.day03.AppStart;

import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




// @Component       // 1. 스프링 컨테이너에 객체(빈) 등록
// @Controller      // 2. HTTP 서블릿 지원 + @Component 포함
@RestController     // 3. 응답 Content-type을 apllication/json 설정 + @Controller
// 활용 : VIEW (HTML)  -> @Controller  , json(값)  -> @RestController
@RequestMapping("/day03")  // *클래스내 메소드들의 공통 URL 정의
public class RestController2 {
    private final AppStart appStart_2;
    private final AppStart appStart_1;
    private final AppStart appStart;

    RestController2(AppStart appStart, AppStart appStart_1, AppStart appStart_2) {
        this.appStart = appStart;
        this.appStart_1 = appStart_1;
        this.appStart_2 = appStart_2;
    }

    // 1. 해당 클래스가 @RestController이면 @ResponseBody 생략 가능 
    @GetMapping("/task5")  // 중복없는 URL을 정의해야함. 
    public String task5( ) { return "서버에서 응답하는 메세지"; }

    // ------------ 요청 매개변수 --------------

    //  2. @RequestParam이란 ? 요청 content-type : form 또는 쿼리스트링의 매개변수 매핑/연결 , 생략가능
    @GetMapping("/task6")     // 클래스내 동일한 URL에 대해서는 @RequestMapping에서 정의한다. 
    public int task6(@RequestParam String name, @RequestParam int age ){
        System.out.println(name );  System.out.println(age);
        return 6;
    }

    // 3. http://localhost:8080/day03/task7/name=유재석&age=10&count=90 
    @GetMapping("/task7")
    public int task7( String name ,    // @RequestParam  생략가능
         @RequestParam (name = "age") int age ,   // @RequestParam  (name = "매핑할 매개변수명")
        @RequestParam( required = false , defaultValue = "10")int count
        // @RequestParam(required = "필수여부" , defaultvalue = "기본값") 
    ){
        System.out.println(name); System.out.println(age); System.out.println(count);
        return 7;
    }

    // 4. http://localhost:8080/day03/task8?name=유재석&age=10
    @DeleteMapping("/task8")
    public int task8(@RequestParam Map<String,Object> map) {
    System.out.println(map);
    return 8;
}

    
    // 5. http://localhost:8080/day03/task9?name=유재석&age=10
    @DeleteMapping("/task9")
    public int task9(@ModelAttribute ExamDto examDto){
        System.out.println(examDto);
        return 9;
    }   

    // 6. 
    @GetMapping("/task10/{name}/{age}")  // /task10/{유재석}/{10}
    public int task10( @PathVariable(name="name")String name , 
                        @PathVariable (name ="age")int age ){
        System.out.println(name); System.out.println(age);
        return 10;
    }

    // 7. http://127.0.0.1:8080/day03/task11    /    본문 : {"name" " : "유재석" , "age" : 10 }
    @PostMapping("/task11")
    public int task11(@RequestBody ExamDto examDto ) {
        System.out.println(examDto);
        return 11;
    }
    
    
}

/*
    요청 Request  --------------->
                            HTTP
                     <---------------- 응답Response
    * HTTP content-type : 전송하는 데이터의 타입 뜻함.
    쿼리스트링이란? URL?매개변수명-값&매개변수명=값
        - GET / POST / PU / DELETE 모두사용가능
    1. @RequestParam : 쿼리스트링 또는 content-type : application/x-www-form-urlencoded 일때 사용
    2. @ModelAttribute(생략가능) : + DTO 매핑
    3. @PathVariable : 경로구분자 
    4. @RequestBody : POST랑 PUT 만 가능
        -> POST / PUT 메소드만 body(본문-경로상의 값 노출이 없다.) 지원한다. 

*/
