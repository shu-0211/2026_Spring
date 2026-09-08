package example.SpringPr.practice5.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import example.SpringPr.practice5.model.dto.BoardDto;
import example.SpringPr.practice5.service.BoardService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RequestMapping ("/api/board")
@RestController 
public class BoardController {
    @Autowired private BoardService boardService;

    @PostMapping("")
    public Boolean 게시글등록(@RequestBody BoardDto boardDto) {
        return boardService.게시글등록(boardDto);
    }

    @GetMapping("")
    public List<BoardDto> 게시글목록조회() {
        return boardService.게시글목록조회();
    }

    @DeleteMapping ("")
    public boolean 게시글삭제(@RequestParam (name="id")int id,@RequestParam (name="password")String password){
        return boardService.게시글삭제(id,password);
    }
    
    

}
