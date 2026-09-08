package example.SpringPr.practice4.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.SpringPr.practice4.dto.CourseDto;
import example.SpringPr.practice4.dto.EnrollDto;
import example.SpringPr.practice4.dto.StudentDto;
import example.SpringPr.practice4.entity.CourseEntity;
import example.SpringPr.practice4.entity.EnrollEntity;
import example.SpringPr.practice4.entity.StudentEntity;
import example.SpringPr.practice4.repository.CourseRepository;
import example.SpringPr.practice4.repository.EnrollRepository;
import example.SpringPr.practice4.repository.StudentRepository;

@Service 
public class CourseService {
    @Autowired private  CourseRepository courseRepository;

    public boolean 과정등록(CourseDto courseDto){
        CourseEntity courseEntity = courseDto.toEntity();
        CourseEntity savedCourseEntity = courseRepository.save(courseEntity);
        if(savedCourseEntity.getCourseId() >= 1){ return true ;}

        return false;
    } // 과정 등록 end

   public List<CourseDto> 전체과정조회(){
        // 1. 과정 담아오기 
        List<CourseEntity> courseEntities = courseRepository.findAll();

        // 2. 전체 Entity를 Dto로 변환
        List<CourseDto> courseDtos = new ArrayList<>();

        courseEntities.forEach((courseEntitiy)->{
            CourseDto courseDto = CourseDto.from(courseEntitiy);
            courseEntitiy.getEnrollEntities().forEach((aaa)->{
                StudentDto studentDto = StudentDto.from(aaa.getStudentEntity());
                courseDto.getStudentDtos().add(studentDto);
            });
            courseDtos.add(courseDto);
        });
        return courseDtos;
        
        // 3. 과정 DTO에 학생목록 추가 과정 -> 수강기록 -> 학생정보
   }


}
