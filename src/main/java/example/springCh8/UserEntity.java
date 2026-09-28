package example.springCh8;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table (name = "users")
@Data @NoArgsConstructor @AllArgsConstructor
public class UserEntity implements UserDetails {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id" , updatable = false)
    private Long id;
    
    @Column (nullable = false,unique = true)
    private String email;

    private String password;

    @Builder 
    public UserEntity(String email, String password , String auth){
        this.email = email;
        this.password = password;
    }

    @Override //  권한 반환
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority("user"));
    }

    @Override   // 사용자의 id를 반환(고유한 값)
    public String getUsername(){
        return email;
    }

    @Override   // 사용자의 패스워드 반환
    public String getPassword(){
        return password;
    }

    @Override   // 계정 만료 여부 반환
    public boolean isAccountNonExpired(){
        // 만료되었는지 확인하는 로직
        return true;    // true -> 아직 만료되지 않았음
    }

    // 계정 잠금 여부 반환
    @Override 
    public boolean isAccountNonLocked(){
        // 계정이 잠금되었는지 확인하는 로직
        return true;  //  true -> 아직 잠금되지않음
    }

    // 패스워드 만료 여부 반환
    @Override 
    public boolean isCredentialsNonExpired(){
        // 패스워드가 만료되었는지 확인하는 로직
        return true; // true -> 만료되지 않았음
    }

    // 계정 사용가능 여부 반환
    @Override 
    public boolean isEnabled(){
        // 계정이 사용 가능한지 확인하는 로직
        return true;
    }

}
