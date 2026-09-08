package example.SpringPr.practice4.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import example.SpringPr.practice4.dto.EnrollDto;
import example.SpringPr.practice4.service.CourseService;
import example.SpringPr.practice4.service.EnrollService;
import example.SpringPr.practice4.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
public class EnrollController {
    @Autowired private EnrollService enrollService;
    
    @PostMapping("/enroll")
    public boolean 수강등록(@RequestBody EnrollDto enrollDto){
        return enrollService.수강등록(enrollDto);
    }

    @GetMapping("/enroll/detail")
    public EnrollDto 수강조회( 
        @RequestParam( name = "enrollId") Integer enrollId){
        return enrollService.수강조회( enrollId );
    }
    
    


}
