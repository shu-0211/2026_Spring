package example.SpringPr.practice3;

import example.SpringPr.practice3.Entity.MovieEntity;
import example.day02.AppStart;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
    @Autowired private MovieRepository movieRepository;

    // [1] 등록
    public boolean 등록(MovieDto movieDto){
        // dto -> entity 변환
        MovieEntity movieEntity = movieDto.toEntity();

        // entitiy 저장
        MovieEntity savedEntity = movieRepository.save(movieEntity);

        // 저장결과 여부
        if(savedEntity.getMovieid() >= 1){
            return true;
        }
        return false;
    }

    // [2] 전체조회
    public List<MovieDto> 전체조회(){
        // 1. 모든 엔티티 조회한다. 
        List<MovieEntity> list = movieRepository.findAll();

        // 2. 모든 엔티티 -> DTO 변환하기 
        // 빈 리스트 생성
        List<MovieDto> list2 = new ArrayList<>();

        list.forEach((aaa)->{
            MovieDto movieDto = MovieDto.from(aaa);
            list2.add(movieDto);
        });
        return list2;
    } // 전체 조회 함수 종료 

    // [3] 개별조회
    public MovieDto 개별조회(int no){
        Optional<MovieEntity> optional =  movieRepository.findById(no);

        if(optional.isPresent()){
            MovieEntity movieEntity = optional.get();
            MovieDto movieDto = MovieDto.from(movieEntity);
            return movieDto;
        }else{
            MovieDto movieDto = new MovieDto();
            System.out.println("등록된 정보 x");
            return movieDto;
        }
    } // 개별조회 함수 end



    // [4] 수정
    @Transactional
    public boolean 수정(MovieDto movieDto){
        // 1. 수정할 엔티티를 찾는다. 
        Optional<MovieEntity> optional =  movieRepository.findById(movieDto.getMovieid());

        // 2. 찾은 엔티티가 존재하면
        if(optional.isPresent()){
            // 3. 엔티티를 거냄
            MovieEntity movieEntity = optional.get();

            // 4. 수정은 setter를 이용하여 수정
            movieEntity.setTitle(movieDto.getTitle());
            movieEntity.setDirector(movieDto.getDirector());
            movieEntity.setReleasedate(movieDto.getReleasedate());
            movieEntity.setRating(movieDto.getRating());
            return true;
        }

        return false;
    } //  수정 함수 end



    // [5] 삭제
    public boolean 삭제(int no){
        movieRepository.deleteById(no);
        Optional<MovieEntity> optional = movieRepository.findById(no);
        if( !optional.isPresent() ){
            return true;
        }else { return false; }
    } //  삭제 함수 end
    
}
