package example.SpringPr.qwer.controller;

import org.springframework.web.bind.annotation.RestController;


import example.SpringPr.qwer.dto.BoardDto;
import example.SpringPr.qwer.service.BoardService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
public class BoardController { 
    @Autowired private BoardService boardService;
    
    @PostMapping("/api/board")
    public boolean 게시글등록(@RequestBody BoardDto boardDto) {
        return boardService.게시글등록(boardDto);
    }

    @GetMapping("/api/board")
    public List<BoardDto> 게시글조회() {
        return boardService.게시글조회();
    }

    @DeleteMapping ("/api/board")
    public boolean 게시글삭제(@RequestParam (name = "id")int id , @RequestParam (name = "password")String password) {
        return boardService.게시글삭제(id,password);
    }   
    
}
