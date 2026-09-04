package example.SpringPr.practice3;

import java.time.LocalDate;
import java.time.LocalDateTime;

import example.SpringPr.practice3.Entity.MovieEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class MovieDto {
    private Integer movieid;
    private String title;
    private String director;
    private LocalDate releasedate;
    private Double rating;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;


    // DTO -> Entity변환
    public MovieEntity toEntity(){
        return MovieEntity.builder()
                .title(this.title)
                .director(this.director)
                .releasedate(this.releasedate)
                .rating(this.rating)
                .build();
    }

    // Entity -> DTO 변환 
    public static MovieDto from(MovieEntity movieEntity){
        return MovieDto  .builder()
                        .movieid(movieEntity.getMovieid())
                        .title(movieEntity.getTitle())
                        .director(movieEntity.getDirector())
                        .releasedate(movieEntity.getReleasedate())
                        .rating(movieEntity.getRating())
                        .createDate(movieEntity.getCreateDate())
                        .updateDate(movieEntity.getUpdateDate())
                        .build();
    }

    
}
