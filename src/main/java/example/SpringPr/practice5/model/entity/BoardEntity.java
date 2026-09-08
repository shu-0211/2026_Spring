package example.SpringPr.practice5.model.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Entity 
@Table (name = "board")
@AllArgsConstructor @NoArgsConstructor  @Data  @Builder 
public class BoardEntity extends BaseTime{

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column (nullable = false)
    private String author;
    @Column (nullable = false)
    private String password;
    @Column (nullable = false)
    private String content;

    // fk 
    @OneToMany (mappedBy = "boardEntity", cascade = CascadeType.ALL)
    @ToString .Exclude // 참조무한루프 막기
    @Builder .Default
    List<CommentEntity> CommentEntities = new ArrayList<>();
    
}
