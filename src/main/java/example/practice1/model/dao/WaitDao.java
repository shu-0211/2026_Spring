package example.practice1.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// import com.mysql.cj.protocol.a.SqlDateValueEncoder;

import example.practice1.model.dto.WaitDto;

public class WaitDao extends BaseDao{
    private WaitDao(){}
    private static final WaitDao instance = new WaitDao();
    public static WaitDao getInstance(){return instance;}

    // [1] 등록
    public boolean save(WaitDto waitDto){
        try{
            String sql = "insert into waiting( phone, people ) values( ? , ? )";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, waitDto.getPhone());
            ps.setInt(2, waitDto.getPeople());

            int result = ps.executeUpdate();

            if(result == 1){
                return true;
            }
        }catch(SQLException e){System.out.println("DB등록 실패 ");}
        return false;
    }

    // [2] 전체 조회
    public ArrayList<WaitDto> findall(){
        ArrayList<WaitDto> list = new ArrayList<>();
        try{
            String sql = "select * from waiting";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                WaitDto waitDto = new WaitDto();
                waitDto.setNo(rs.getInt("no"));
                waitDto.setPhone(rs.getString("phone"));
                waitDto.setPeople(rs.getInt("people"));

                list.add(waitDto);
            }

        }catch(SQLException e){System.out.println("DB전체 조회 실패");}
        return list;
    }

    // [3] 수정
    public boolean update(WaitDto waitDto){
        try{
            String sql = "update waiting set people = ? where no = ? ";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, waitDto.getPeople());
            ps.setInt(2, waitDto.getNo());

            int result = ps.executeUpdate();

            if(result == 1){
                return true;
            }

        }catch(SQLException e){System.out.println("DB 수정 실패");}
        return false;
    }

    // [4]  삭제
    public boolean delete(int no){
        try{
            String sql = "delete from waiting where no = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, no);

            int result = ps.executeUpdate();
        
            if(result == 1){
                return true;
            }

        }catch(SQLException e){System.out.println("DB정보 삭제 실패");}
        return false;
    }
}
