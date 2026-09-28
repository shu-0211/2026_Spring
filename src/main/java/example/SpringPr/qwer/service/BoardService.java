package example.SpringPr.qwer.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.SpringPr.qwer.dto.BoardDto;
import example.SpringPr.qwer.dto.CommentDto;
import example.SpringPr.qwer.entity.BoardEntity;
import example.SpringPr.qwer.entity.CommentEntity;
import example.SpringPr.qwer.repository.BoardRepository;
import example.SpringPr.qwer.repository.CommentRepository;

@Service 
public class BoardService {
    @Autowired BoardRepository boardRepository;
    @Autowired CommentRepository commentRepository;

    public boolean 게시글등록(BoardDto boardDto){
        BoardEntity boardEntity = boardDto.toEntity();
        BoardEntity savedEntity = boardRepository.save(boardEntity);
        if(savedEntity.getId() >= 1){return true;}
        return false;
    }

    public List<BoardDto> 게시글조회(){
        List<BoardEntity> list = boardRepository.findAll();
        List<BoardDto> boardDtos = new ArrayList<>();

        list.forEach((aaa) -> {
            BoardDto boardDto = BoardDto.from(aaa);
            aaa.getCommentEntities().forEach((CommentEntity) -> {
                CommentDto commentDto = CommentDto.from(CommentEntity);
                boardDto.getComments().add(commentDto);
            });
            boardDtos.add(boardDto);
        });
        return boardDtos;
    }

    public boolean 게시글삭제(int id , String password){
         boardRepository.findById(id);
         return false;
    }
}
