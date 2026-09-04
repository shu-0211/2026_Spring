package example.SpringPr.practice3;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import example.day05.TestDto;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
public class MovieController {
    @Autowired private MovieService movieService;

    @PostMapping("/movie")
    public boolean 등록(@RequestBody MovieDto movieDto){
        return movieService.등록(movieDto);
    }
    

   @GetMapping("/movie")
   public List<MovieDto> 전체조회(){
        return movieService.전체조회();
   }

   @GetMapping("/movie/detail")
   public MovieDto 개별조회(@RequestParam (name="movieid") int no){
        return movieService.개별조회(no);
   }

   @PutMapping("/movie")
   public boolean 수정(@RequestBody MovieDto movieDto){
        return movieService.수정(movieDto);
   }

   @DeleteMapping("/movie/{movieid}")
   public boolean 삭제(@PathVariable (name="movieid")int no){
        return movieService.삭제(no);
   }   
   
}
