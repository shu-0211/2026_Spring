package example.미니프로젝트2DB설계.service;

import java.lang.StackWalker.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.미니프로젝트2DB설계.dto.ProductDto;
import example.미니프로젝트2DB설계.entity.CategoryEntity;
import example.미니프로젝트2DB설계.entity.ProductEntity;
import example.미니프로젝트2DB설계.repository.CategoryRepository;
import example.미니프로젝트2DB설계.repository.ProductRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional 
public class ProductService {
    @Autowired private ProductRepository productRepository;
    @Autowired private CategoryRepository categoryRepository;
    
    // 등록
    public  boolean 등록(ProductDto productDto){
        Optional<CategoryEntity> optional = categoryRepository.findById(productDto.getCno());
        if(optional.isPresent()){
            CategoryEntity categoryEntity = optional.get();
            ProductEntity productEntity =  productDto.toEntity(categoryEntity);
            ProductEntity savedProductEntity = productRepository.save(productEntity);
            if(savedProductEntity.getPno() >= 1 ){ return true; }
        }
        return false;
    } //  등록 end

    // 전체조회
    public List<ProductDto> 전체조회(){
        // ProductEntity안에는 CategoryEntitiy 
        List<ProductEntity> productEntities =  productRepository.findAll();
        List<ProductDto> list = new ArrayList<>();
        productEntities.forEach((aaa)->{
            ProductDto productDto = ProductDto.from(aaa);
            list.add(productDto);
        });
        return  list;
    } // 전체조회 end

    // 개별조회
    public ProductDto 개별조회(int pno){
        Optional<ProductEntity> optional = productRepository.findById(pno);
        if(optional.isPresent()){
            ProductEntity productEntity = optional.get();
            ProductDto productDto = ProductDto.from(productEntity);
            return productDto;
        }
        return null;
    } //  개별조회 end

    // 수정
    public  boolean 수정(int pno , ProductDto productDto){
        // 수정하려는 pno가 있는지 확인 
        // 있으면 확인한 엔티티를 dto로 변환
        // 변환하여 받은 매개변수를 이용하여 set으로 꺼낸 거 수정 후 삽입 

        // 입력받은 cno가 맞는지도 확인해야됨. 
        Optional<CategoryEntity> optional2 = categoryRepository.findById(productDto.getCno());
        Optional<ProductEntity> optional = productRepository.findById(pno);
        if(optional.isPresent() && optional2.isPresent()){

            
            ProductEntity productEntity = optional.get(); //  product 꺼내기
            CategoryEntity categoryEntity = optional2.get(); // cetegory꺼내기 

            ProductDto productDto2 = ProductDto.from(productEntity);  // Entitiy dto로 변환

            // 입력받은값 적용
            productDto2.setPname(productDto.getPname());
            productDto2.setPprice(productDto.getPprice());
            productDto2.setPstatus(productDto.isPstatus());
            productEntity = productDto2.toEntity(categoryEntity);
            productRepository.save(productEntity);
            return true;
        }
        return false;
    }  //  수정 end

    public boolean 삭제(int pno){
        Optional<ProductEntity> optional = productRepository.findById(pno);
        if(optional.isPresent()){
            productRepository.deleteById(pno);
            Optional<ProductEntity> optional2 = productRepository.findById(pno);
            if(!optional2.isPresent()){
                return true;
            }
            System.out.println("있긴한데 삭제는 실패");
            return false;
        }
        System.out.println("삭제상품없음");
        return false;
    } // 삭제 end


}
