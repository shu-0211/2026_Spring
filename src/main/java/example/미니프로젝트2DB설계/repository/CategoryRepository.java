package example.미니프로젝트2DB설계.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.미니프로젝트2DB설계.entity.CategoryEntity;

@Repository 
public interface CategoryRepository extends JpaRepository<CategoryEntity,Integer>{
    
}
