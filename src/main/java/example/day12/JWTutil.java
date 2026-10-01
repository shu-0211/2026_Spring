package example.day12;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;


@Component      // Spring MVC 패턴이 아닌 일반 객체(빈)

public class JWTutil {
    @Value("${jwt.secret}")          // @Value("$(파일내 속성명)") 
    private String key;

    private SecretKey secretKey;

    // sha알고리즘 + 비밀키(임의로) 조합 -> hmacSha
    @PostConstruct      // 객체 생성시 의존성 (@value)가  완료된 후에 아래 메소드가 1번 호출 되도록 하는 어노테이션 
    public void init(){
        this.secretKey = Keys.hmacShaKeyFor(key.getBytes(StandardCharsets.UTF_8));
    }
    // hmacsha 알고리즘  :  단방향 , 대칭키 (바이트로 변환 하여 설정)

    // [3] JWT REfresh 토큰 생성 메서드
    public String createRefreshToken (Long mno){
        return Jwts.builder()                               // 토큰 생성시작
                .claim("type", "REFRESH")       
                .subject(mno + "")
                .issuedAt(new Date())
                .expiration(new Date( new Date().getTime() + 1000L * 60 * 60 * 24 * 7 ))    // 엑세스 토큰 보다 만료기간 길게 
                .signWith(secretKey)
                .compact();                                 //  생성된 토큰 문자열 반환
    }

    // [1] JWT ACCESS 토큰 생성 메소드 
    public String createAccessToken(Long mno){
        String jwt = Jwts.builder()   //토큰생성시작
                .claim("type", "ACCESS")
                .subject(mno+"")   // ( 주로 식별번호 , 권한 )
                .issuedAt(new Date()) // 새성시간 , new Date() 현재시간
                .expiration(new Date(new Date().getTime() + 1000L * 60 * 30))   // 토큰 만료 30분시간 
                // new Date() 현재시간 , new Date().getTime() 현재시간초 , *60(1분) *60(1분)
                .signWith(secretKey)    // 비밀키로 전자서명
                .compact();     // 토믄 생성 끝 , 토큰 정보 문자열로 반환 
        System.out.println(jwt);

        return jwt;
    }

    // [2] JWT 토큰 검증 메소드 
    public Long getMnoFromToken(String token){
        try{
            Claims claims = Jwts.parser() // 파싱
                    .verifyWith(secretKey)  // 전자서명을 이용한 검증 
                    .build()
                    .parseSignedClaims(token)   // 파싱할 토큰 
                    .getPayload();      // JWT안에 payload 값 반환
            Long mno =  Long.parseLong(claims.getSubject());
            System.out.println(mno);
            return  mno;        // 토큰 검증이 성공이면 회원번호 반환 
        }catch(Exception e){ return null; }   // 
    } // end 

    // 
}
