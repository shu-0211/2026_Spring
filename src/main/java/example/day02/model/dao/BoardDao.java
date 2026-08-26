package example.day02.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


import example.day02.model.dto.BoardDto;

public class BoardDao extends BaseDao {
    private BoardDao(){}
    private static final BoardDao instance = new BoardDao();
    public static BoardDao getInstance(){ return instance; }

    //  [1] 등록
    public boolean save(BoardDto boardDto){

        try{
            String sql = "insert into board( content, writer ) values( ? , ? )";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,boardDto.getContent());
            ps.setString(2,boardDto.getWriter());

            // ps.execute() 는 단순실행만 해줌 , ps.executeUpdate( ) 실행후 반영된 레코드 수를 반환
            int result =  ps.executeUpdate();

            if(result ==1 ){
                return true;
            }

        }catch(SQLException e){System.out.println("DB등록 실패 ");}
        return false;   // 등록실패시 실패 반환
    }

     public ArrayList<BoardDto> findAll( ){
        ArrayList<BoardDto> list = new ArrayList<>(); // 2.7 레코드 정보 들을 담을 리스트
        try{
            String sql = "select * from board"; // 2.1 SQL 작성한다.
            PreparedStatement ps = conn.prepareStatement( sql ); // 2.2 SQL 기재한다. *예외발생 
            // 2.3 ?매개변수 대입한다.<생략>
            ResultSet rs =  ps.executeQuery(); // 2.4 기재된 SQL 실행 , .executeQuery() select
            // 2.5 SQL 결과( select 조회 결과는 항상 테이블로 반환한다. ) 즉] 레코드 하나씩 타입변환
            while( rs.next() ){ // rs.next() : 다음 레코드(행) 이동 , 마지막 레코드까지 하나씩 이동 반복 뜻 // 레코드 수만큼 반복
                // 2.6 현재 레코드의 필드값 들을 --> DTO 변환
                BoardDto boardDto = new BoardDto(); 
                boardDto.setNo( rs.getInt("no") ); // rs.get타입( "가져올속성명" )
                boardDto.setContent( rs.getString("content") );
                boardDto.setWriter( rs.getString("writer") );
                // 2.7 변환한 DTO --> 리스트에 담기
                list.add( boardDto );
            }
        }catch( SQLException e ){ System.out.println(e); } 
        // 2.8 리스트 반환
        return list; 
    } // 전체조회 end 

 	
    // [3] 개별수정 DAO
    public boolean update( BoardDto boardDto ){
        try{
            String sql = "update board set content = ? where no = ? ";// 1.1 SQL 작성
            PreparedStatement ps = conn.prepareStatement(sql); // 1.2 SQL 기재 *예외*
            ps.setString( 1 , boardDto.getContent() );// 1.3 SQL내 ? 매개변수대입
            ps.setInt( 2 , boardDto.getNo() );
            int result = ps.executeUpdate(); // 1.4 SQL 실행
            if( result == 1 ) return true; // 1.5 실행 결과 반환
        }catch( SQLException e ){ System.out.println( e ); }
        return false; // 1.5 실행 결과 반환
    }

     // [4] 개별삭제 DAO 
    public boolean delete( int no ){
        try{ String sql = "delete from board where no = ?";
            PreparedStatement ps = conn.prepareStatement( sql );
            ps.setInt( 1 , no ); // SQL 문법내 첫번째 ? 에 매개변수 값 대입 
            int result = ps.executeUpdate();
            if( result == 1 ) return true;
        }catch( SQLException e ){ System.out.println( e ); }
        return false;
    }
    

}
