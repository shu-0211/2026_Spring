package example.asdfasdf.service;

import example.SpringPr.practice5.controller.BoardController;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.asdfasdf.dto.BoardDto;
import example.asdfasdf.dto.CommentDto;
import example.asdfasdf.entity.BoardEntity;
import example.asdfasdf.repository.BoardRepository;

@Service 
public class BoardService {
    @Autowired private  BoardRepository boardRepository;

 

    // 게시글등록
    public boolean 게시글등록(BoardDto boardDto){
        BoardEntity boardEntity = boardDto.toEntity();
        BoardEntity savedEntity = boardRepository.save(boardEntity);
        if(savedEntity.getId()>=1){ return true; }
        return false;
    } // 게시글 등록 end

    // 게시글조회
    public List<BoardDto> 게시글조회(){
        List<BoardEntity> list = boardRepository.findAll();
        // entity -> dto로 변환할 배열선언
        List<BoardDto> boardDtos = new ArrayList<>();
        list.stream().forEach((aaa) -> {
            BoardDto boardDto = BoardDto.from(aaa);
            boardDto.setComments(aaa.getCommentEntities().stream().map(CommentDto::from).toList());  //코맨트 다 변환한건데 
            boardDtos.add(boardDto);
        });



        return boardDtos;
    } // 게시글 조회 end 


    // 게시글 삭제 
    public  boolean 게시글삭제(int id , String password){
        BoardEntity boardEntity = boardRepository.findById(id).orElse(null);
        if(boardEntity.getPassword().equals(password)){
            boardRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
