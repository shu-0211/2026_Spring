package example.SpringPr.practice4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import example.SpringPr.practice4.dto.StudentDto;
import example.SpringPr.practice4.service.StudentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class StudentController {
    @Autowired private StudentService studentService;

    @PostMapping("/student")
    public boolean 학생등록(@RequestBody StudentDto studentDto) {
        return studentService.학생등록(studentDto);
    }

    @DeleteMapping ("/student")
    public boolean 학생삭제(@RequestParam (name="studentId")int studentId){
        return studentService.학생삭제(studentId);
    }
    
}
