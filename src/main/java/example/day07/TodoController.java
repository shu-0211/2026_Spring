package example.day07;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class TodoController {
    @Autowired private TodoRepository todoRepository;
}
