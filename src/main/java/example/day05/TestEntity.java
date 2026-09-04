package example.day05;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "test")
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class TestEntity extends BaseTime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer no;

    @Column(name="name" , nullable = false , length = 100 , unique = true) //  제약조건 설정
    private String name;    // 이름

    @Column( columnDefinition = "varchar(100) default '제품설명' not null")
    private String descri;    // 설명

    @Column(insertable = true , updatable = true)
    private Integer price;  // 가격

    // + 제품 등록일 , 제품 수정일 -> BaseTime 상속, 모든 테이블에 다 들어가야하기 때문에 
}

/*
    @Column ( name ="필드명") // 생략시 자동으로 자바 맴버변수명으로 지정됨.
        @Column  nullable = null을 허용할지 허용하지 않을 건지 
        @Column  length =  문장열길이 ~255
        @Column  columnDefinition = "SQL 구문"
        @Column  insertable ="insert여부" /updatable =true -> 업데이트 여부
*/
