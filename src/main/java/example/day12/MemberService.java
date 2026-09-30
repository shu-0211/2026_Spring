package example.day12;

import java.lang.StackWalker.Option;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service @RequiredArgsConstructor 
public class MemberService {
    private final MemberRepository memberRepository;
    // *** 비크립트(암호화 사용) 라이브러리 객체주입
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  

    // [1]  회원가입 = 등록 = Create = C , Dto -> Entity -> sava 
    public boolean signup(MemberDto memberDto){
        MemberEntity memberEntity = memberDto.toEntity();

        // 저장하기전에 평문 -> 암호문으로 변환 passwordEncoder.encode(평문)
        // password
        String 암호문 = passwordEncoder.encode(memberDto.getMpwd());
        memberEntity.setMpwd(암호문);

        MemberEntity savedEntity = memberRepository.save(memberEntity);

        if(memberEntity.getMno() >= 1){ return true;}
        return false;
    } // 회원가입 end

    // [2] 로그인
    public MemberDto login(MemberDto memberDto){
        // 1) 컨트롤러에게 로그인시 입력받은 아이디/비밀번호 받는다. 
        // 2) 입력받은 아이디가 존재하는지 검증 , findByMid 추상정의함. 
        MemberEntity memberEntity = memberRepository.findByMid(memberDto.getMid());
        if(memberEntity == null) return null;

        // 3) 존재하면 **** 평문(로그인시입력받은비밀번호) 과 암호문(회원가입시입력받은비밀번호) 비교!!! ****
        // passwordEncoder.matches("평문", "암호문");
        boolean 비밀번호일치 = passwordEncoder.matches(memberDto.getMpwd(), memberEntity.getMpwd());

        if(비밀번호일치 == false)return  null; // 로그인 실패 

        // 4) entity --> dto 변환하여 반환) , 로그인 전용 loginDto 있으면 더 좋다.
        return MemberDto.from(memberEntity);
    } // 로그인 end

    // [3]  내 정보 조회 (PK 조회)
    public MemberDto getMyInfo(Long mno){
        // 1) 컨트롤러에게 조회할 회원번호를 받는다. 

        // 2) findById
        Optional<MemberEntity> optional = memberRepository.findById(mno);
        if(optional.isPresent()){
            MemberEntity memberEntity = optional.get();
            return MemberDto.from(memberEntity);
        }
        return null;
    }
    


}
