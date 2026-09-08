package example.SpringPr.practice5.service;

import example.SpringPr.practice5.Repository.CommentRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import example.SpringPr.practice5.Repository.BoardRepository;
import example.SpringPr.practice5.model.dto.BoardDto;
import example.SpringPr.practice5.model.dto.CommentDto;
import example.SpringPr.practice5.model.entity.BoardEntity;



@Service 
public class BoardService {
    @Autowired private BoardRepository boardRepository;



    public boolean 게시글등록(BoardDto boardDto){
        BoardEntity boardEntity = boardDto.toEntity();
        BoardEntity savedEntity = boardRepository.save(boardEntity);
        if(savedEntity.getId()>=1){ return true ;}
        return false;
    }

    // 게시글 목록조회
    public List<BoardDto> 게시글목록조회(){
        // 게시글 목록을 가져온다
        // 1. 게시글 목록 배열만들기
        // 가져온 게시글 에 관련된 댓글을 가져와서 배열에 저장한다. 
        // 1. 가져온 게시글 목록에서 반복문
        // 2. 하나를 꺼내어 그 pk와 일치하는 값이 있는지 찾기 
        // 3. board의 pk값을 가지고 있는 댓글을 찾아서 dto로 변환후 바로 push
        // 4. 반복이 끝나면 반환
        List<BoardEntity> boardEntities =  boardRepository.findAll();

        // 반환을 위해 담을 리스트 
        List<BoardDto> boardDtos = new ArrayList<>();

        //
        boardEntities.forEach((boardEntity)->{
            BoardDto boardDto = BoardDto.from(boardEntity);

            boardEntity.getCommentEntities().forEach((commentEntity)->{
                CommentDto commentDto = CommentDto.from(commentEntity);
                boardDto.getComments().add(commentDto);
            });
            boardDtos.add(boardDto);
        });
        return boardDtos;
    } // 게시글 조회 함수 end

    // 게시글삭제
    public boolean 게시글삭제(int id, String password){
        
        // Optional<BoardEntity> optional2 = boardRepository.findById(password);
        BoardEntity boardEntity = boardRepository.findById( id ).orElse( null );
        if(boardEntity != null){
            if(boardEntity.getPassword().equals(password)){
                boardRepository.deleteById(id);
                return true;
            }
        }
        return false;
    } // 게시글 삭제 end
}
