package example.SpringPr.practice4.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import example.SpringPr.practice4.entity.CourseEntity;
import example.SpringPr.practice4.entity.EnrollEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor @AllArgsConstructor  @Builder @Data 
public class CourseDto {
    private  Integer courseId;
    private  String courseName;

    private  LocalDateTime createdAt;
    private  LocalDateTime updatedAt;

    // 학생목록 ??
    @Builder .Default
    private List<StudentDto> studentDtos = new ArrayList<>();

    // Dto -> Entity
    public CourseEntity toEntity(){
        return CourseEntity.builder()
                .courseName(this.courseName)
                .build();
    } // f end

    // Entity -> Dto 
    public static CourseDto from(CourseEntity courseEntity){
        return CourseDto.builder()
                        .courseId(courseEntity.getCourseId())
                        .courseName(courseEntity.getCourseName())
                        .createdAt(courseEntity.getCreatedAt())
                        .updatedAt(courseEntity.getUpdatedAt())

                        .build();
    } // f end



} // class end

