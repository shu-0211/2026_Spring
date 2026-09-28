package example.asdfasdf.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.asdfasdf.dto.CommentDto;
import example.asdfasdf.entity.BoardEntity;
import example.asdfasdf.entity.CommentEntity;
import example.asdfasdf.repository.BoardRepository;
import example.asdfasdf.repository.CommentRepository;

@Service 
public class CommentService {
    @Autowired private CommentRepository commentRepository;
    @Autowired private BoardRepository boardRepository;


    // 댓글 등록
    public boolean 댓글등록(CommentDto commentDto){
        // 1. commentDto 변환 
        // 2. commentEntity에 있는 boardId가 board테이블에 있는지 확인 
        // 3. 있으면 commentEntity저장후 true 반환
        // 4. 없으면 false 반환
        CommentEntity commentEntity = commentDto.toEntity();
        BoardEntity boardEntity = boardRepository.findById(commentDto.getBoardId()).orElseGet(null);
        //
        commentEntity.setBoardEntity(boardEntity);
        if(boardEntity.getId() >=1 ){ 
            CommentEntity savedEntity = commentRepository.save(commentEntity);
            if(savedEntity.getId() >= 1){ return true;}
        }
        return false;
    } // 댓글 등록 end

    // 댓글 삭제 
    public boolean 댓글삭제(int id , String password){
        CommentEntity commentEntity = commentRepository.findById(id).orElse(null);
        if(commentEntity.getPassword().equals(password)){
            commentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
