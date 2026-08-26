package example.practice1.controller;


import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;

import example.practice1.model.dao.WaitDao;
import example.practice1.model.dto.WaitDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
public class WaitController {
    private WaitDao wd = WaitDao.getInstance();

    @PostMapping("/waiting/save")
    // [1] 등록
    public boolean save(WaitDto waitDto){
        boolean result = wd.save(waitDto);
        return result;
    }

    @GetMapping("/waiting/findall")
    // [2] 전체 조회
    public ArrayList<WaitDto> findall(){
        ArrayList<WaitDto> result = wd.findall();
        return result;
    }

    @PutMapping("/waiting/update")
    // [3] 수정
    public Boolean update(WaitDto waitDto){
        boolean result = wd.update(waitDto);
        return result;
    }

    @DeleteMapping("/waiting/delete")
    // [4]  삭제
    public boolean delete(int no){
        boolean result = wd.delete(no);
        return result;
    }


}
