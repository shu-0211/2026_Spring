package example.day11;

import example.day08.ApiController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.val;

import java.time.Duration;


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
@RequestMapping ("/api/member")
@CrossOrigin (origins = "http://localhost:5173" , allowCredentials = "true")  // allowCredentials : 쿠키를 포함 하겠다. 
public class MemberController {
    private final MemberService memberService;
    private final JWTutil jwTutil;

    
    @GetMapping("")
    public String test(HttpServletRequest request) {
        
        // 1) HttpServletRequest : HTTP 요청이 들어오면 요청 정보가 담겨 있는 객체
        System.out.println(request.getRemoteAddr()); // 요청할 클라이언트의 IP
        System.out.println(request.getHeader("User-Agent"));    // 요청한 클라이언트 브라우저 정보
        System.out.println(request.getSession());   //요청한 클라이언트의 세션객체 정보

        // 2) 세션객체란 ? 톰켓 서버내 브라우저 마다 독립적인 저장소
        // 주로 : 로그인 성공 정보, 인증번호 저장(DB저장할 필요없음) , 비회원제 장바구니 등 일시적인 휘발성 메모리 
        HttpSession session = request.getSession(); // 세션 객체내 여러개 정보 저장 가능 
        
        System.out.println(session.getId());                    // 식별 번호 확인 가능 
        System.out.println(session.getCreationTime());          // 세션 생성시간()
        System.out.println(session.getLastAccessedTime());      // 세션 마지막 접근 시간
        System.out.println(session.getMaxInactiveInterval());   // 세션 생명주기 ( 기본값 30분 )

        // 3) 세션 정보 저장 = 로그인 / 호출 = 마이페이지 / 삭제 = 로그아웃 
        session.setAttribute("data", "사과");  // map 구조임 , 키 : 값
        // data 이름(key) 으로 사과(data) 저장

        System.out.println(session.getAttribute("data"));
        session.invalidate();   // 세션 초기화 


        return session.getId();
    } // test() end

    // [1]  회원가입 
    @PostMapping("/signup")
    public boolean signup(@RequestBody MemberDto memberDto) {
        return memberService.signup(memberDto);
    }

    // [2] 로그인 + 세션(인증 성공시 성공한 회원정보 저장 / 왜? 로긍니 성공한 회원이 글쓰기/제품등록 등등 FK 용도)
    @PostMapping("/login")
    public MemberDto login(@RequestBody MemberDto memberDto, HttpServletResponse response) {
        // 1. 서비스 에게 인증 / 로그인 확인 (기존유지)
        MemberDto result = memberService.login(memberDto);
        if(result == null)return null;   // 로그인 실패시 

        // 2. 로그인 성공 시쿠키 생성/발급  ************* 쿠키 값을 jwt 안전하게 변경 *******************8
        // 쿠키는 세션과 다르게 클라이언트 저장 되므로 회원번호 만 저장 ( 민감한정보는 쿠키에 넣지 말자 )
        // ResponseCookie cookie = ResponseCookie.from("쿠키명" , "쿠키값").build();
        // 정수를 문자 타입으로 변환하는 방법 1 : 정수 + "" , String.valeOf(정수)

        //4. 토큰 발급 요청 
        String jwt = jwTutil.createToken(result.getMno()); // mno -> jwt

        ResponseCookie cookie = ResponseCookie.from("login_member" , jwt)
                                        .path("/")
                                        .maxAge(Duration.ofDays(1))  // 유효기간 1일
                                        .httpOnly(true)           // JS를 이용한 탈취 방지  , xss공격 
                                        .secure(false)              // HTTPS에서만 사용 , 개발단계:False , 배포단계 true
                                        .sameSite("Lax")            // CSRF 공격 방어 
                                        .build();                           // 쿠키 생성 끝

        // 3. 응답 헤더에 쿠키 등록 , response.setHeader()
        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        
        return result;


    }

    // [3] 내정보조회 + 세션 (이미 로그인된 회원이 내정보 요청 )
    @GetMapping("/me")
    public MemberDto getMyInfo(
        // @CookieValue (value="쿠키명") ) { // 요청한 브라우저의 쿠키 가져오기 }
        @CookieValue  (value = "login_member" , required = false) String token){
            // 1. 만약에 token이 없다면 비로그인 
            if(token == null )return null;
            // ****************** 쿠키에 저장된 token 이용하여 회원번호 찾기 *************
            Long loginMno = jwTutil.getMnoFromToken(token);



            // 2. 로그인 중이면 서비스에게 회원정보 요청
            // 참고: 문자 -> 정수 변환 방법1) 기본타입.parse타입(문자)
            return memberService.getMyInfo(loginMno);
    }

    // [4] 로그아웃 + 세션 ( 초기화 )
    @PostMapping("/logout")
    public boolean logout(HttpServletResponse response) {
        // 1. 삭제할 쿠키명과 동일한 이름으로 maxAge(0) 하여 재발급
        ResponseCookie cookie = ResponseCookie.from("login_member" , "")
                                                .path("/")              // 모든곳에서 로그아웃 가능하도록 , 전체 
                                                .maxAge(0)      // 바로삭제 
                                                .httpOnly(true).secure(false)
                                                .build();

        // 2. 응답객체내 해더에 쿠키 포함 
        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return true;
    }
    
    
    
    
    
}
