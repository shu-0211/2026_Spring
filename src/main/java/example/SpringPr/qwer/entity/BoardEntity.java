package example.SpringPr.qwer.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@AllArgsConstructor @NoArgsConstructor  @Data  @Builder 
@Entity @Table (name = "board")
public class BoardEntity extends BaseTime{
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String author;
    private String password;
    private String content;

    @OneToMany (mappedBy="boardEntity")
    @ToString .Exclude
    @Builder .Default
    List<CommentEntity> commentEntities = new ArrayList<>();
    
}
