package example.SpringPr.practice3;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.SpringPr.practice3.Entity.MovieEntity;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity,Integer> {

    
}
