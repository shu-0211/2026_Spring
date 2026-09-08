package example.SpringPr.practice4.service;

import example.SpringPr.practice1.AppStart;
import java.lang.StackWalker.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.SpringPr.practice4.dto.CourseDto;
import example.SpringPr.practice4.dto.EnrollDto;
import example.SpringPr.practice4.entity.CourseEntity;
import example.SpringPr.practice4.entity.EnrollEntity;
import example.SpringPr.practice4.entity.StudentEntity;
import example.SpringPr.practice4.repository.CourseRepository;
import example.SpringPr.practice4.repository.EnrollRepository;
import example.SpringPr.practice4.repository.StudentRepository;


@Service 
public class EnrollService {
    
    @Autowired private EnrollRepository enrollRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private CourseRepository courseRepository;

  

    public boolean 수강등록(EnrollDto enrollDto){
        // fk 들이 존재한는지 확인 
        Optional<CourseEntity> optional = courseRepository.findById(enrollDto.getCourseId());
        Optional<StudentEntity> optional2 = studentRepository.findById(enrollDto.getStudentId());
        if(optional.isPresent() && optional2.isPresent()){
            // 각 optional에서 entity를 꺼냄
            // 그 값을 넘겨서 dto변환
            CourseEntity courseEntity = optional.get();
            StudentEntity studentEntity = optional2.get();

            // 저장을 위해 Entitiy로 변환
            EnrollEntity enrollEntity = enrollDto.toEntity(courseEntity, studentEntity);
                
            EnrollEntity savedEntity = enrollRepository.save(enrollEntity);

            // 확인 
            if(savedEntity.getEnrollId() >= 1){ return true; }

            // 값은 있는데 저장 실패
            return false;
        }
        return false;
    } // 수강등록 end

    public EnrollDto 수강조회( Integer enrollId ){
        // Optional< > 클래스는 null 예외검사 메소드 제공 , isPresent() 있으면true/false , orElse( 없을때자료 )
        EnrollEntity enrollEntity = enrollRepository.findById(enrollId).orElse(null);
        return EnrollDto.from(enrollEntity);
    }
    
}
