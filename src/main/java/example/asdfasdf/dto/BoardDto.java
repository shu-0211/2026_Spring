package example.asdfasdf.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import example.asdfasdf.entity.BoardEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor @Data @Builder 
public class BoardDto {
    private  Integer id;
    private String author;
    private String password;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    // 게시글에 있을 댓글들, 값대입안해도 기본값 생성해야함
    @Builder .Default
    List<CommentDto> comments = new ArrayList<>();

    // DTO -> Entity 
    public BoardEntity toEntity(){
        return BoardEntity.builder()
        .author(this.author)
        .password(this.password)
        .content(this.content)
        .build();
    }

    // Entity -> Dto 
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
