package example.day02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 스프링 : 프레임워크이므로 다양한 도구와 틀 제공 받음
// @ 어노테이션 : 코드에 추가적인 설명과 의미 부여할 때 사용 ( 라벨/주석 )

// 1. @SpringBootApplication  1) 내장 톰캣 세팅 2)서블릿(Controller/컴포넌트) 등록
@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        // 2. spring 실행 , SpringBoot x  /  SpringApplication o
        // SpringApplication.run( 현재클래스명.class );  
        // // 클래스.class : 클래스 메타정보(맴버변수/생성자/메소드) 반환
        // SpringApplication.run ( Springboot 메타정보 );
        SpringApplication.run(AppStart.class);
        // 3. ctrl+F5: 실행, 주의할점 : 2개 이상 실행 불가능
        // 4. 실행확인 : http://localhost:8080
    }   //  main end
} //  class end 
