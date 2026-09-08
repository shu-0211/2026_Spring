package example.SpringPr.practice3.Entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="movie")
@AllArgsConstructor @NoArgsConstructor @Builder @Data 
public class MovieEntity extends BaseTime{
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Integer movieid;

    @Column(name = "title")
    private String title;

    @Column(name = "director")
    private String director;

    @Column(name = "releasedate")
    private LocalDate releasedate;

    @Column(name = "rating")
    private Double rating;

}
