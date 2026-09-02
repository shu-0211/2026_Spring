package example.SpringPr.practice2;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class BoardService {
    private final BoardRepository boardRepository;

    // [1] 게시물 등록
    public boolean testWrite(BoardEntity entity){
        
        BoardEntity savedEntity = boardRepository.save(entity);
        if(savedEntity.getNo() >= 1)return true;
        return false;
    } //  등록 end

    // [2] 게시물 전체조회
    public List<BoardEntity> testPrint(){
        return boardRepository.findAll();
    } // 전체 조회 end

    // [3] 게시물 개별조회
    public BoardEntity testDetail(int no){
        List<BoardEntity> list =  boardRepository.findAll();
        for(BoardEntity boardEntity : list){
            if(boardEntity.getNo() == no){
                return boardEntity;
            }
        }
        BoardEntity b = new BoardEntity(0,"false","false");
        return b;
    } //  개별 조회 end

    // [4] 게시물 삭제
    public boolean testDelete(int no){
        boardRepository.deleteById(no);
        return true;
    } // 삭제 end

    // [5] 게시물 수정
    @Transactional  // 
    public boolean testUpdate(BoardEntity entity){
        Optional<BoardEntity> optional = boardRepository.findById(entity.getNo());
        if(optional.isPresent()){
            BoardEntity savEntity = optional.get();

            savEntity.setContent(entity.getContent());
            return true;
        }
        return false;
    } // 수정 end


}
