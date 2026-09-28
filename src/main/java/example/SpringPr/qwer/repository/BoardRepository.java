package example.SpringPr.qwer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.SpringPr.qwer.entity.BoardEntity;
import jakarta.persistence.criteria.CriteriaBuilder.In;

@Repository 
public interface BoardRepository extends JpaRepository<BoardEntity,Integer> {

    
} 