package example.day05;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter // getter
@NoArgsConstructor
@MappedSuperclass       // DB테이블을 만들지 않고 상속만 시키겠다 . ( 부모 전용 )
@EntityListeners(AuditingEntityListener.class)   //  엔티티 생명 주기 이벤트를 감지하는 리스너 등록
public class BaseTime {

    // 1. 레코드 생성 시점 
    @CreatedDate
    private LocalDateTime  createDate;

    @LastModifiedDate
    // 2. 레코드 변경 시점 
    private LocalDateTime updateDate;
}
