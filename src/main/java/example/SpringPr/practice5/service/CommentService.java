package example.SpringPr.practice5.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.SpringPr.practice5.Repository.BoardRepository;
import example.SpringPr.practice5.Repository.CommentRepository;
import example.SpringPr.practice5.model.dto.CommentDto;
import example.SpringPr.practice5.model.entity.BoardEntity;
import example.SpringPr.practice5.model.entity.CommentEntity;

@Service 
public class CommentService {
    @Autowired private CommentRepository commentRepository;
    @Autowired private BoardRepository boardRepository;

    // 댓글등록
    public boolean 댓글등록(CommentDto commentDto){
        CommentEntity commentEntity =  commentDto.toEntity();
        BoardEntity boardEntity = boardRepository.findById( commentDto.getBoardId() ).orElse(null);
        commentEntity.setBoardEntity(boardEntity);
        CommentEntity savedCommentEntity = commentRepository.save(commentEntity);
        if(savedCommentEntity.getId() >=1 ){ return true; }
        return false; 
    } // 댓글등록 end

    // 댓글삭제
    public boolean 댓글삭제(int commentId , String password){
        CommentEntity  commentEntity = commentRepository.findById(commentId).orElse(null);
        
        if(commentEntity.getPassword().equals(password)){
            commentRepository.deleteById(commentId);
            return true;
        }
        return  false;
    } //  댓글 삭제 end
}
