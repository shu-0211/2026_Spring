package example.day04;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service  // 해당 클래스가 비즈니스 로직 담당하는 객체(빈) 등록
public class ExamService {
    private final ExamRepository examRepository;

    public List<ExamEntity> findAll(){

        // 리포지토리 호출
        // 리포지토리.findAll() : (구현체) select SQL 지원
        // 반환값 : 매핑된 테이블의 모든 레코드(엔티티)반환
        return examRepository.findAll();
    } //findAll() end

    // [2] 저장
    public boolean 저장(ExamEntity entity){
        // 리포지토리 호출
        // 리포지토리객체.save(저장할entity) : insert 지원
        // save 반환값은 영속(매핑/지원)된 엔티티 반환
        ExamEntity savedEntity = examRepository.save(entity);

        // 즉] save된 엔티티가 pk가 존재하면 저장성공
        if(savedEntity.getEno() >= 1)return true;
        return false;

    }  // save() end

    // [3] 삭제
    public boolean delete(int no){
        // 리포지토리 호출
        // 리포지토리 객체 .deleteById(삭제할 pk번호)
        // .deleteById는 반환값이 없는 void라 삭제 여부를 지금 알수가없는데
        // 그걸 Findxxx을 이용하여 알수 있따. 
        examRepository.deleteById(no);
        return true;
    }  // delete() end

    // [4] 수정
    @Transactional  // 트렌잭션이란  : 여러개 sql 하나의 단위로 묶음
    // 만약에 여러개 SQL중에 하나라도 SQl 오류이면 전체 ROLLBACK(취소) ,   모두 성공하면 COMMIT
    // 활용처 : 계좌이체   , 회원가입포인트(회원가입/최초포인트지급) : 2개 이상 기능을 하나로 묶음
    public boolean update(ExamEntity entity){
        // 1. 영속된 엔티티 조회 [PK: 수정할 번호]
        //  리포지토리객체 .findbyID(조회할 pk번호) : select SQL 지원
        // 반환타입 : Optional<엔티티>
        // Optional 클래스란 ? 본문(객체) 감싼 클래스( 왜? null예외 안전하게 사용하기 위해)
        Optional<ExamEntity> optional = examRepository.findById(entity.getEno());

        // 2. 조회된 결과 엔티티 여부 확인
        if ( optional.isPresent()) {  // 객체가 있으면 true , 없ㅇ면 false
            ExamEntity savEntity = optional.get();  // 래핑된 Optional 에서 엔티티 꺼내기

            // 3. 만약에  엔티티가 존재하면 수정, update sql대신에 setter
            savEntity.setEname(entity.getEname());
            return true;
        }
        return false;
    }

}
