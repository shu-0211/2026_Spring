package example.SpringPr.practice4.service;

import java.nio.file.OpenOption;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.SpringPr.practice4.dto.StudentDto;
import example.SpringPr.practice4.entity.StudentEntity;
import example.SpringPr.practice4.repository.StudentRepository;

@Service 
public class StudentService {
    @Autowired private StudentRepository studentRepository;

    public boolean 학생등록(StudentDto studentDto){
        StudentEntity studentEntity = studentDto.toEntity();
        StudentEntity saveEntity = studentRepository.save(studentEntity);
        if(saveEntity.getStudentId() >= 1){ return true;}
        return false;
    } // 학생등록 end

    public boolean 학생삭제(int studentId){
        Optional<StudentEntity> optional = studentRepository.findById(studentId);
        if(optional.isPresent()){
            studentRepository.deleteById(studentId);
            return true;
        }
        return false;
    }
}
