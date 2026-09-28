package example.springCh8;

import lombok.Data;

@Data 
public class AddUserRequest {
    private String email;
    private String password;
}
