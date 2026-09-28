package example.day07;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity @Table (name = "todo")
public class TodoEntity {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String content;
    private boolean done;
}
