package example.SpringPr.practice2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;



@Repository
public interface BoardRepository extends JpaRepository<BoardEntity, Integer>{
    /*
        extends JpaRepository < 조잘할 엔티티명 , 조작할 엔티티 PK 타입.
        1. 기본 CRUD 제공받음 . save(), findBy() , findAll() , deleteById(List<BoardEntity> findByNo(Integer no);
        2. 페이징 / 정렬 제공 받음
        3. 쿼리 커스텀 제공받음. 
    */
}
