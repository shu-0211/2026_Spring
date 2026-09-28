package example.asdfasdf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import example.asdfasdf.dto.CommentDto;
import example.asdfasdf.service.CommentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping ("/api/board/comments")
@RestController 
public class CommentController {
    @Autowired private CommentService commentService;

    @PostMapping("")
    public boolean 댓글등록(@RequestBody CommentDto commentDto) {
        return commentService.댓글등록(commentDto);
    }

    @DeleteMapping ("")
    public boolean 댓글삭제(@RequestParam (name = "commentId")int id , @RequestParam  (name = "password")String password){
        return commentService.댓글삭제(id,password);
    }
    
}
