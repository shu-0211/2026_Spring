package example.day04;

import java.util.List;

import org.hibernate.annotations.Audited;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RequiredArgsConstructor    // final 맴버변수 생성자 자동
@RestController  // 싱글톤 만들기
@ResponseBody
public class ExamController {
    // * 서비스객체 (주입) 불러오기
    // @RequiredArgsConstructor 이거 하던지 @Autowired 하던지해야됨
    // @Autowired 이거는 final 빼야됨. 
    private final ExamService examService;

    // [1] 전체 조회
    @GetMapping("/day04/exam")
    public List<ExamEntity> findAll(){
        System.out.println("ExamController.findAll()");

        // 서비스 호출
        return examService.findAll();
    }  // findAll() end

    // [2] 저장
    @PostMapping("/day04/exam")     
    public boolean 저장(@RequestBody ExamEntity entity){
        // 서비스 호출
        return examService.저장(entity);
    }

    // [3] 삭제
    @DeleteMapping("/day04/exam")
    public boolean delete(@RequestParam (name = "no")int no){
        return examService.delete(no);
    } // delete end

    // [4] 수정
    @PutMapping("/day04/exam")
    public boolean update(@RequestBody ExamEntity entity ) {
       
        
        return examService.update(entity);
    }
    
    
}
