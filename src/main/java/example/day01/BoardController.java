package example.day01;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

// 1. 해당 컨트롤러에게 HTTP(웹 기술) 적용하기 <- 서블릿 필요(톰캣포함(스프링부트포함))
// 2. 서블릿에게 상속(해당 클래스로부터 맴버변수/메소드 물려받기) , extends HttpSerlet
// 3. 물려받은 기능( init, service , destory ) 재정의 --> 오버라이딩
// 4. HTTP doXXX 메소드 오버라이딩하여 기능 구현 --> 컨트롤러 역할
// 5. 해당 컨트롤러에 HTTP 주소 등록하기 , @webServlet ( "/주소정의 " )
public class BoardController extends HttpServlet {
    @Override public void init() throws ServletException{
        super.init();
    }

     @Override void service(HttpServletRequest req, HttpServletResponse) throws ServletException, IOException{
        super.service(req,resp);
    }

    // [3] 서블릿이 사라질때 (서버 종료될때 ) 1번 실행되는 메소드
    @Override public void destroy ( ) { super.estory }

    // [4-1] doGet : HTTP 요청이 GET이면
    @Override
    protected void dopost(HttpServletRequest req)
}
