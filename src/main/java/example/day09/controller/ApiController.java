package example.day09.controller;

import org.springframework.web.bind.annotation.RestController;

import example.day09.model.dto.ApiDto;
import example.day09.service.ApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@CrossOrigin (value = "http://localhost:5173")
@RestController 
@RequiredArgsConstructor 
@RequestMapping("")
public class ApiController {
    private final ApiService apiService;

    // 전체조회 
    @GetMapping
    public List<ApiDto> 전체조회() {
        return apiService.전체조회();
    }

    // 글쓰기
    @PostMapping("/write")
    public boolean 글쓰기(@RequestBody ApiDto apiDto){
        return apiService.글쓰기(apiDto);
    }
    
    
}
