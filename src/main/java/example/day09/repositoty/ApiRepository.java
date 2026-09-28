package example.day09.repositoty;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.day09.model.entity.ApiEntity;

@Repository 
public interface ApiRepository extends JpaRepository<ApiEntity,Integer>{
    
}
