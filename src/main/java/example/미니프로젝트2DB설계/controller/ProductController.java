package example.미니프로젝트2DB설계.controller;


import org.springframework.web.bind.annotation.RestController;

import example.미니프로젝트2DB설계.dto.ProductDto;
import example.미니프로젝트2DB설계.service.ProductService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
public class ProductController {
    @Autowired private ProductService productService;

    // 등록
    @PostMapping("/product")
    public boolean 등록( @RequestBody ProductDto productDto ){
        return productService.등록(productDto);
    }
    
    // 전체조회
    @GetMapping("/product")
    public List<ProductDto> 전체조회() {
        return productService.전체조회();
    }

    // 개별조회 
    @GetMapping("/product/detail")
    public ProductDto 개별조회(@RequestParam(name = "pno")int pno){
        return productService.개별조회(pno);
    }
    
    // 수정
    @PutMapping("/product/{pno}")
    public Boolean 수정(@PathVariable (name="pno") int pno, @RequestBody ProductDto productDto) {
        return productService.수정(pno,productDto);
    }

    // 삭제
    @DeleteMapping ("/product")
    public  boolean 삭제(@RequestParam (name = "pno")int pno){
        return productService.삭제(pno);
    }
    
}
