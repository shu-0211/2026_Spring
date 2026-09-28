package example.asdfasdf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import example.asdfasdf.dto.BoardDto;
import example.asdfasdf.service.BoardService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RequestMapping ("/api/board")
@RestController 
public class BoardController {
    @Autowired  private  BoardService boardService;

    //게시글 등록
    @PostMapping("")
    public boolean 게시글등록(@RequestBody BoardDto boardDto){
        return boardService.게시글등록(boardDto);
    }

    @GetMapping("")
    public List<BoardDto> 게시글조회() {
        return boardService.게시글조회();
    }

    // 게시글삭제
    @DeleteMapping ("")
    public boolean 게시글삭제(@RequestParam (name = "id") int id , @RequestParam (name = "password")String password){
        return boardService.게시글삭제(id, password);
    }
    
    
}
