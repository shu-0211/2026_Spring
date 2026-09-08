package example.SpringPr.practice5.model.dto;

import java.time.LocalDateTime;

import example.SpringPr.practice5.model.entity.BoardEntity;
import example.SpringPr.practice5.model.entity.CommentEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor  @NoArgsConstructor  @Data @Builder 
public class CommentDto {
    private Integer id;
    private String author;
    private String password;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // fk
    // board 테이블 pk 
    private Integer boardId;

    // Dto -> Entity
    public CommentEntity toEntity(){
        return CommentEntity.builder()
        .author(this.author)
        .password(this.password)
        .content(this.content)
        .build();
    }

    // Entity -> Dto
    public static CommentDto from(CommentEntity commentEntity){
        return CommentDto.builder()
        .id(commentEntity.getId())
        .author(commentEntity.getAuthor())
        .password(commentEntity.getPassword())
        .content(commentEntity.getContent())
        .createdAt(commentEntity.getCreatedAt())
        .updatedAt(commentEntity.getUpdatedAt())
        .build();
    }
}
