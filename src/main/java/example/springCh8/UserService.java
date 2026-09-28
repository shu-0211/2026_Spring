package example.springCh8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.security.autoconfigure.SecurityProperties.User;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserService implements UserDetailsService {
    
    private final UserRepository userRepository;
    
    // 수정된 부분: final을 지우고 @Autowired와 @Lazy를 붙입니다.
    @Lazy
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override 
    public UserEntity loadUserByUsername(String email){
        return userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException((email)));
    }

    public Long save(AddUserRequest addUserRequest){
        return userRepository.save(UserEntity.builder()
                .email(addUserRequest.getEmail())
                // 비밀번호 암호화 
                .password(bCryptPasswordEncoder.encode(addUserRequest.getPassword()))
                .build()).getId();
    }

}
