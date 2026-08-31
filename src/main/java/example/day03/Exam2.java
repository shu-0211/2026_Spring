package example.day03;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

public class Exam2 {
    public static void main(String[] args) {
        Student s1 = new Student(); // @NoArgsConstructor
        Student s2 = new Student("유재석",100,90); //AllArgsConstructor 
        s1.setKor(95); // 3.@setter
        System.out.println( s2.getKor( ) ); // 4.@Getter
        // 5. @ToString
        System.out.println(s2.toString());

        // 6. 빌더 패턴 이용한 객체 생성
        Student s3 = Student.builder()//  - 빌더패턴 시작
                    .kor(100)
                    .name("강호동")
                    .math(95)
                    .build();
            // 즉] new 생성자명 ( ) ; [VS] 클래스명.builer().build();
            // 클래스명.메소드명(), 메소드가 static 이면 객체 필요없다.
    }
}
@Builder
@NoArgsConstructor     // 매개변수 없는 생성자 (자동)생성
@AllArgsConstructor     // 전체 매개변수 있는 생성자 (자동)생성
// @RequiredArgsConstructor // final 맴버변수의 생성자 (자동)생성
@Getter @Setter
@ToString  // 맴버변수 문자열 출력 메소드 (자동) 생성ㄴ
@Data   // setter + getter + RequiredArgsConstructor + toString
@EqualsAndHashCode // 객체내 맴버변수의 값 모두 비교 메소드 (자동)생성
class Student {
    private String name ; 
    private int kor;  // 국어점수
    private int math; // 수학점수
    
    // 2. 생성자  -> 롬봄 어노테이션이 대체 
}