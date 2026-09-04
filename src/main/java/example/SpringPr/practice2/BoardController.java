package example.SpringPr.practice2;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RequiredArgsConstructor    
@RequestMapping("/test")
@RestController
public class BoardController {

    
    private final BoardService boardService;
    

    // [1] 게시물 등록
    @PostMapping("")
    public boolean testWrite(@RequestBody BoardEntity entity) {
        return boardService.testWrite(entity);
    }
    

    // [2] 게시물 전체조회
    @GetMapping("")
    public List<BoardEntity> testPrint() {
        System.out.println("BoardController.testPrint()");
        return boardService.testPrint();
    }
    

    // [3] 게시물 개별조회
    @GetMapping("/detail")
    public BoardEntity testDetail(@RequestParam int no) {
        return boardService.testDetail(no);
    }
    

    // [4] 게시물 삭제
    @DeleteMapping("{no}")
    public boolean testDelete(@PathVariable (name ="no")int no){
        return boardService.testDelete(no);
    }


    // [5] 게시물 수정
    @PutMapping("")
    public boolean testUpdate(@RequestBody BoardEntity entity) {
        return boardService.testUpdate(entity);
    }

}
