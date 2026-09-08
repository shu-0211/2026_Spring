package example.day06;


import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

public class Exam1 {
    public static void main(String[] args) {
        // [1] 리터럴
    int a = 3;   // a변수가 3을 참조
    int b = 3;   // b 변수가 3 참조
    // 두 변수가 참조하는 값은 총 몇개인가요? -> 1개

    // [2] 참조란? 어떠한 값의 위치
    String c = new String("유재석");
    String d = new String("강호동");
    // 두 변수가 참조하는 값은 총 몇개인가요 -> 2개 

    Test t = new Test(); 
    t.name = new String("유재석");

    // 자바 참조
    // 1] '자유' 카테고리 등록
    Category c1 = new Category( 1 , "자유" , new ArrayList<>() );
    // c1 참조 몇개하고 있나요? , c1 -> category(101번지)

    // 2] '자유' 카테고리에 게시물 작성
    Board b1 = new Board(1, "제목1", c1);
    // b1 참조 몇개 하고 있나요? 1개 , b1 -> Board(101번지) -> Category(201번지) , String /기본타입 제외

        // *] b1을 통해 c1 알 수 있나요? -> 가능 , 왜? board에 category들어있으니가
        // *] JPA 개발자는 이 구조 --> db 연관관계 (join) 사용 가능하겠다. 단방향 참조 (FK)
        // *] c1을 통해 b1(참조) 알 수있나요? -> 모름 , 왜냐면 category에 board가 없으니까
        // *] JPA 개발자는 
    // 3] category에 board를 넣어주자
    c1.getList().add(b1);
        // c1 -> category -> list(board)
        // *] c1 통해 b1 (참조)알 수 있나요? 예
        // *] Jpa 서로 참조가능한 구조 : 양방향 참조
    // System.out.println(b1);
        // b1 -> c1 -> b1 -> c1 -> ~ 무한참조 , <순환참조>
        // 양방향쪽에 @Tostring.Exclude 주입한다. 
        // toString() 이란 ? Object(슈퍼) 클래스의 객체 주소값 반환 함수 
        // + 오버라이딩 : 객체 주소값 대신에 문자열로 반환 함수 (주로)
    System.out.println( b1 );
        // 데이터베이스 단방향 : 참조[FK] 테이블에 PK테이블의 PK값을 저장한다.
        // 데이터베이스 양방향 : X , 참조/매핑 테이블 ( 실무적으로 권장 x ) 
        // 결론 : JPA 에서는 양방향 , DB는 양방향 없다. 
        // 실무에서는 양방향 비권장  / 불필요한 자료들까지 불러오니까
    }


}
@Data @AllArgsConstructor
class Board {
    private int bno;
    private String title;
    private Category category; // 참조
}
@Data @AllArgsConstructor
class Category{
    private int cno;
    private String cname;
    @ToString.Exclude // toString 사용 금지 
    private List<Board> list = new ArrayList<>();
}
@Data
class Test{
    String name;
}