package example.SpringPr.qwer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.SpringPr.qwer.entity.CommentEntity;

@Repository 
public interface CommentRepository extends JpaRepository<CommentEntity,Integer>{

    
} 
