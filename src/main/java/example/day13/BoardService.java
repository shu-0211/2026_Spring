 
 	
package example.day13;

import example.day08.ApiController;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;
    private final FileService fileService;

    // [1] 등록
    public boolean boardWrite(BoardDto dto) {
            String savedFileName = null;
            // 1. 첨부파일 존재하면 업로드 진행 
            if(dto.getFile() != null && !dto.getFile().isEmpty()){
                savedFileName = fileService.fileUpload(dto.getFile());
                if(savedFileName == null)return false;  //다운로드 실패시 null  
            }

            // 3. 엔티티에 다운로드한 파일명 추가하기 
            BoardEntity entity = dto.toEntity();
            entity.setFileName(savedFileName);

            // 4. 엔티티 저장 
            boardRepository.save(entity);
            return true;
    }
    // [2] 전체 조회
    public List<BoardDto> boardFindAll() {
        return boardRepository.findAll().stream()
                .map(BoardDto::fromEntity)
                .collect(Collectors.toList());
    }
    // [3] 개별 조회
    public BoardDto boardFindById(Long id) {
        BoardEntity entity = boardRepository.findById(id).orElse(null);
        if (entity != null) {
            return BoardDto.fromEntity(entity);
        }
        return null;
    } // 개별조회 end


    // [4] PK로 첨부파일 조회 
    public String getFileName(Long id){
        Optional<BoardEntity> optional = boardRepository.findById(id);
        if(optional.isPresent()){
            return optional.get().getFileName();
        }
        return null;
    }

    
}