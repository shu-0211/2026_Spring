package example.day09.service;

import java.util.List;

import org.springframework.stereotype.Service;

import example.day09.model.dto.ApiDto;
import example.day09.model.entity.ApiEntity;
import example.day09.repositoty.ApiRepository;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ApiService {
    private final ApiRepository apiRepository;

    // 전체조회
    public List<ApiDto> 전체조회(){
        List<ApiEntity> list = apiRepository.findAll();
        // entity를 dto로 반환
        List<ApiDto> list2 = list.stream().map(ApiDto::from).toList();

        return list2;
    }   

    // 글쓰기
    public boolean 글쓰기(ApiDto apiDto){
        ApiEntity apiEntity = apiDto.toEntity();
        ApiEntity savedEntity = apiRepository.save(apiEntity);
        if(savedEntity.getIdx() >= 1 ){ return true;}
        return false;
    }
}
