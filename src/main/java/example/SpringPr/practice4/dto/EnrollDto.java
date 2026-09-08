package example.SpringPr.practice4.dto;

import java.time.LocalDateTime;

import example.SpringPr.practice4.entity.CourseEntity;
import example.SpringPr.practice4.entity.EnrollEntity;
import example.SpringPr.practice4.entity.StudentEntity;
import example.day06.CategoryEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor  @AllArgsConstructor  @Builder  @Data 
public class EnrollDto {
    private Integer enrollId;
    private String status;

    // 과정 pk 
    private Integer courseId;
    private  String courseName;
    // 학생 pk
    private  Integer studentId;
    private  String studentName;

    private  LocalDateTime createdAt;
    private  LocalDateTime updatedAt;

    // Dto -> Entity
    public  EnrollEntity toEntity(CourseEntity courseEntity , StudentEntity studentEntity){
        return EnrollEntity.builder()
            .status(this.status)
            .courseEntity(courseEntity)
            .studentEntity(studentEntity)
            .build();
    } //  f end


    // Entity -> Dto
    public static EnrollDto from(EnrollEntity enrollEntity){
        return EnrollDto.builder()
        .enrollId(enrollEntity.getEnrollId())
        .status(enrollEntity.getStatus())
        .createdAt(enrollEntity.getCreatedAt())
        .updatedAt(enrollEntity.getUpdatedAt())
        .courseId(enrollEntity.getCourseEntity().getCourseId())
        .courseName( enrollEntity.getCourseEntity().getCourseName())
        .studentId(enrollEntity.getStudentEntity().getStudentId())
        .studentName( enrollEntity.getStudentEntity().getStudentName() )
        .build();
    } // f end
}
