package example.SpringPr.practice5.model.dto;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import example.SpringPr.practice5.model.entity.BoardEntity;
import example.SpringPr.practice5.model.entity.CommentEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor @Data @Builder 
public class BoardDto {
    private Integer id;
    private String author;
    private String password;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // + 달린 댓글듯 
    @Builder .Default
    List<CommentDto> comments = new ArrayList<>();

    // Dto -> Entitty
    public BoardEntity toEntity(){
        return BoardEntity.builder()
                .author(this.author)
                .password(this.password)
                .content(this.content)
                .build();
    }

    public static BoardDto from(BoardEntity boardEntity){
        return BoardDto.builder()
                    .id(boardEntity.getId())
                    .author(boardEntity.getAuthor())
                    .password(boardEntity.getPassword())
                    .content(boardEntity.getContent())
                    .createdAt(boardEntity.getCreatedAt())
                    .updatedAt(boardEntity.getUpdatedAt())
                    .build();
    }

}
