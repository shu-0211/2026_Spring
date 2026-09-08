package example.SpringPr.practice4.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity @Table (name = "enroll")
@AllArgsConstructor @NoArgsConstructor @Builder @Getter 
public class EnrollEntity extends BaseTime{
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer enrollId;

    @Column (nullable = false)
    private String status;
    
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name="course_id")
    private CourseEntity courseEntity;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name="student_id")
    private StudentEntity studentEntity;
}
