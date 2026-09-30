package example.day11;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


@Repository 
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
    // JPA 사용 시 기본적인 CURD 메소드 제공 , save findAll findById deleteById 등등
    // * 메소드쿼리(망명규칙)또는 네이티브쿼리 추가 정의 

    // findByXxx: XXX에 필드명 넣어서 조회 추상메소드 만들기 , 주의할점 카멜표기법 !
    MemberEntity findByMid(String mid); // mid를 이용하여 엔티티를 조회 
    Optional<MemberEntity> findByMname(String mname);
}
