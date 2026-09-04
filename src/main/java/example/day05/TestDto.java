package example.day05;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TestDto {  // 서로다른 계층간 이동객체 (Controller에서는 엔티티 사용 금지 )
    // 엔티티와 동일하게 맴버변수 구성 : 기능별로 DTO 구성 / 예 : 등록DTO , 조회DTO  , 수정DTO 
    private Integer no;
    private String name;
    private String descri;
    private Integer price;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;

    // 바꺼야하는 이유 , Entity는 외부에 노출을 시키면 안돼서 DTo를 만드는 것임. 
    // DTO --> Entity 함수 : Service -> Controller  , toEntity() , 주로 save/update 할때 많이 쓰임
    public TestEntity toEntity( ){
        return TestEntity.builder() // 빌더 패턴이란 new 대신에 객체 생성을 메소드로 하는 방식. 
                        .name(this.name)
                        .descri(this.descri)
                        .price(this.price)
                        .build();   // 빌더 패턴 끝
    }

    // Entity --> DTO : Controller -> Service ( Dto를 Entity로 바꿔야됨) / from(Entity entity)   /   주로 find
    // static 이란 ? 인스턴스 없이 호출가능 메소드 , 맴버변수
    public static TestDto from( TestEntity testEntity){
        return TestDto.builder()        // 빌더 시작, 순서 개수 상관없이 자유롭게 객체 생성가능
                        .name(testEntity.getName())
                        .descri(testEntity.getDescri())
                        .price(testEntity.getPrice())
                        .createDate(testEntity.getCreateDate())
                        .updateDate(testEntity.getUpdateDate())
                        .no(testEntity.getNo())
                        .build();
    }
}
