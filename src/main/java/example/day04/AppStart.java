package example.day04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        SpringApplication.run(AppStart.class);
    }
}
// http://localhost:8080

/*
    JPA 영속성이란? 자바의 데이터가 사라지지 않게 데이터베이스 저장
        -> 자바 프로그램 ( 휘발성 / 영구저장불가능 )
        -. 데이터베이스 ( 비휘발성 )

    설계순서
    1. SQL 설계 
    2. DB 연동하는 properties 
    3. DB에서 사용할 ENTITY / 엔티티나 dto 먼저 만드는게 좋음 
    // DB연동이 되는지 부터 확인하고 CRUD를 만드는게 좋음. 
*/