package example.day06;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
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

@Entity @Table(name="board")
@AllArgsConstructor @NoArgsConstructor @Builder @Data
public class BoardEntity {
    @Id
    private Integer bno;
    private String bname;

    // 단방향 참조 , 자바에서는 맴버변수가 Entity DB에서는 fk만 저장
    @ManyToOne  // M:1  , 다수가 하나에게 참조
    @JoinColumn(name="cno")  // 주로 pk와 동일하게 
    private CategoryEntity categoryEntity;

    // 양방향 참조
    @OneToMany(mappedBy = "boardEntity")
    @ToString.Exclude
    @Builder.Default
    private List<ReplyEntity> replyList = new ArrayList<>();
}
