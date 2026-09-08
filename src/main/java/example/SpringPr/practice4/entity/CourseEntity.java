package example.SpringPr.practice4.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter 
@Entity @Table (name="course")
@NoArgsConstructor @AllArgsConstructor @Builder 
public class CourseEntity extends BaseTime{
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer courseId;

    @Column (nullable = false)
    private String courseName;

    @OneToMany (mappedBy = "courseEntity" , cascade = CascadeType.ALL , fetch = FetchType.LAZY)
    @ToString .Exclude
    @Builder .Default  // 빌더패턴사용시 초기값 사용
    private List<EnrollEntity> enrollEntities = new ArrayList<>();

}
