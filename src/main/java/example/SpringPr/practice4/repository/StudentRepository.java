package example.SpringPr.practice4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.SpringPr.practice4.entity.StudentEntity;

@Repository 
public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {

    
} 
