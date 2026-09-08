package example.미니프로젝트2DB설계.dto;

import java.time.LocalDateTime;

import org.springframework.data.annotation.LastModifiedDate;

import example.미니프로젝트2DB설계.entity.CategoryEntity;
import example.미니프로젝트2DB설계.entity.ProductEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor  @AllArgsConstructor @Builder @Data
public class ProductDto {
    private Integer pno;   // pk
    private String pname;
    private int pprice;
    private boolean pstatus;
    private Integer cno;
    private LocalDateTime createDate;  // 
    private LocalDateTime updateDate;  //

    // Dto -> Entity변환
    public ProductEntity toEntity(CategoryEntity categoryEntity){
        return ProductEntity.builder()
                            .pname(this.pname)
                            .pprice(this.pprice)
                            .pstatus(this.pstatus)
                            .categoryEntity(categoryEntity)
                            .build();

    }

    // Entity -> Dto 변환
    public  static ProductDto from( ProductEntity productEntity ){
        return  ProductDto.builder()
            .pno(productEntity.getPno())
            .pname(productEntity.getPname())
            .pprice(productEntity.getPprice())
            .pstatus(productEntity.isPstatus())
            .createDate(productEntity.getCreateDate())
            .updateDate(productEntity.getUpdateDate())
            .cno(productEntity.getCategoryEntity().getCno())
            .build();
    }

}




