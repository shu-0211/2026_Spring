
 	
package example.day13;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") // React 로컬 포트 허용
@RestController
@RequiredArgsConstructor 
@RequestMapping("/api/board")
public class BoardController {
    private final FileService fileService;
    private final BoardService boardService;
    // 등록
    // Multipart/form -data --> @ModelAttribute 또는 생략
    @PostMapping("/write")
    public boolean write(@ModelAttribute BoardDto dto) {
        return boardService.boardWrite(dto);
    }

    // 전체 조회
    @GetMapping("/list")
    public List<BoardDto> list() {
        return boardService.boardFindAll();
    }

    // 개별 조회
    @GetMapping("/view")
    public BoardDto view(@RequestParam ( name = "id") Long id) {
        return boardService.boardFindById(id);
    }

    // [4] 다운로드 
    @GetMapping("/download/{id}")
    public void download(@PathVariable(name = "id") Long id , HttpServletResponse response){
        // 1. 다운로드 받을 게시물 번호화 HTTP 응답 객체 가져온다. 
        // 2. 다운로드 받을 게시물 번호화 업로드 파일명 조회 
        String filename = boardService.getFileName(id);

        // 3. 만약에 파일명이 존재하면 다운로드 진행
        if(filename != null){
            fileService.fileDownload(filename,response);
        }
        
    }

}