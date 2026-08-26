package example.day02.controller;

import org.springframework.web.bind.annotation.RestController;

import example.day02.model.dao.BoardDao;
import example.day02.model.dto.BoardDto;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



/*
    컨트롤러에 서블릿( HTTP 프로토콜 사용 가능하게 기능 제공하는 클래스 ) 기능 달기 
    HTTP기능 : GET PUT POST DELETE HEAD 등등
    * 레거시(과거) 코드는 상속받아 서블릿 구현
    * 스프링은 @controller 내 서블릿이 포함. 
    
    1. 웹기술 포함할 컨트롤러 클래스 위에 @Controller 또는 반환타입이 JSON이면 RestController쓰고 ( application/json ) 이것만 자동
        * HTTP content type : http 통해 데이터 받은 곳에서 데이터 사용하는 타입/규칙/가이드 , 기술아님 명칭만 해줌
        text/html , application/json , form 등등
        -> 나머지는 타입을 지정해줘야 됨. 
   
    2. 해당 메소드 마다의 URL  정의 
        * URL 정의시 http://127.0.0.1:8080 (도메인)  이후 경로 정의
        1. PostMapping("/URL") : HTTP 메소드중에 POST 메소드 매핑/연결/대응 어노테이션
*/

 	
@RestController    // content type
public class BoardController {
    private BoardDao bd = BoardDao.getInstance();
    
    // [1] 등록
    @PostMapping("/board/save")
    public boolean save( BoardDto boardDto ){
        boolean result = bd.save(boardDto);
        return result;
    } // 등록 end


    // [2]  전체 조회
    @GetMapping("/board/findall")
    public ArrayList<BoardDto> findAll(){
        ArrayList<BoardDto> result = new ArrayList<>();
        result = bd.findAll();
        return result;
    }

 	
    // [3] 개별수정 Controller
    @PutMapping( "/board/update" )
    public boolean update( BoardDto boardDto ){
        return bd.update( boardDto );
    }

 	
    // [4] 개별삭제 Controller
    @DeleteMapping( "/board/delete" )
    public boolean delete( int no ){
        return bd.delete( no );
    }


} // class end 
