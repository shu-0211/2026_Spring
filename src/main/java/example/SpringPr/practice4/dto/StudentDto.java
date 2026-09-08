package example.SpringPr.practice4.dto;

import java.time.LocalDateTime;

import example.SpringPr.practice4.entity.StudentEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor  @NoArgsConstructor  @Data  @Builder 
public class StudentDto {
    private Integer studentId;
    private String studentName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // DTO -> Entity
    public StudentEntity toEntity(){
        return StudentEntity.builder()
                        .studentName(this.studentName)
                        .build();
    } // f end

    // Entity -> DTO
    public static StudentDto from(StudentEntity studentEntity){
        return StudentDto.builder()
                        .studentId(studentEntity.getStudentId())
                        .studentName(studentEntity.getStudentName())
                        .createdAt(studentEntity.getCreatedAt())
                        .updatedAt(studentEntity.getUpdatedAt())
                        .build();
    }// f end

} // class end
