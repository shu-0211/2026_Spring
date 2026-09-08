package example.SpringPr.practice4.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import example.SpringPr.practice4.dto.CourseDto;
import example.SpringPr.practice4.service.CourseService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
public class CourseController {
    @Autowired private CourseService courseService;

    // 과정등록
    @PostMapping("/course")
    public boolean 과정등록(@RequestBody CourseDto courseDto) {
        return courseService.과정등록(courseDto);
    }

    
    // 전체과정조회
    @GetMapping("/course")
    public List<CourseDto> 전체과정조회() {
        return courseService.전체과정조회();
    }
    

    
}
