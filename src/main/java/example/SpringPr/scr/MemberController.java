package example.SpringPr.scr;

import example.SpringPr.practice3.MovieController;
import example.day08.ApiController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.val;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequiredArgsConstructor 
public class MemberController {
    
    public static int no = 1;

    // 세션 저장
    // 세셔 꺼내와서 비어있어면 저장
    @GetMapping("/api/session/add")
    public String test(HttpServletRequest request ,@RequestParam (name = "data") String data) {
        HttpSession session = request.getSession();
        session.setAttribute("data"+no, data);
        String nono = "data"+no;
        no++;

        if(session.getAttribute(nono) == null)return "세션저장실패";

        return "세션저장성공";
        // if(session.getAttribute("data") == null){
        //     List<String> list = new ArrayList<>();
        //     list.add(data);
        //     session.setAttribute("data", list);
        //     return true;
        // }

        // List<String> list = (List<String>)session.getAttribute("data");
        // list.add(data);
        // return true;
        
    } // test() end

    // 세션 전체조회 
    @GetMapping ("/api/session/all")
    public List<String> sessionfindall(HttpServletRequest request){
        HttpSession session = request.getSession();
        if(session == null) return null;
        List<String> list = new ArrayList<>();
        for(int i = 1 ; i <= no; i++){
            String str = "data"+i;
            list.add((String)session.getAttribute(str));
        }
        return list;
    } // 전체 조회 

    

    // 쿠키 등록
    @GetMapping ("/api/cookie/add")
    public String cookiesave(@CookieValue (value = "data" , required = false ) String cookiedata ,
     @RequestParam (name = "data")String data ,
     HttpServletResponse response){

        String qwer = (cookiedata != null) ? cookiedata + "_" + data : data ;

        // 인코딩
        String encodedValue = URLEncoder.encode(qwer, StandardCharsets.UTF_8);

        ResponseCookie cookie = ResponseCookie.from("data",encodedValue)
                                            .path("/")
                                            .build();

        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return "쿠키저장성공";

    }


    // 쿠키 조회 
    @GetMapping ("/api/cookie/all")
    public List<String> cookiefindall(@CookieValue (value = "data" , required = false) String cookiedata , 
    HttpServletResponse response ){
        if(cookiedata == null) return null;
        List<String> list = new ArrayList<>();
        String [] str = cookiedata.split("_");

        for(String s : str){
            list.add(s);
        }
        return list;
    }


 
    
    
    
}
