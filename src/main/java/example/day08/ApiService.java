package example.day08;

import example.SpringPr.practice1.AppStart;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;


@Service 
public class ApiService {

    // 서비스키 안전하게 application.properties 에서 관리 , 즉] 프로젝트간 api키는 github push하지않기  
    // @value("${api.public-data.service-key}")
    @Value ("${api.public-data.service-key}")
    private String serviceKey;

    // 2. WebClient 객체 빌더패턴 생성
        WebClient webClient = WebClient.builder().build();

    // 1. 
    public Map<String,Object> test1(){
        // 1. API 주소(공공데이터 신청한 API요청 URL)
        String url = "https://api.odcloud.kr/api/15052602/v1/uddi:855807e2-fe8a-4e47-8a5a-ce1894e410d7_201909031553";
        url += "?page="+1;
        url += "&perPage="+10;
        url += "&serviceKey="+serviceKey;


        // 3. WebClient 객체 이용한 api요청하고 응답받기
        Map<String,Object> response = webClient.get()     // .http메소드명 , http get메소드
                                        .uri(url)                               // url는 http주소상에 자원(쿼리스트링)까지 포함       
                                        .retrieve()                             //요청 결과 반환 결과 수신
                                        .bodyToMono(Map.class)                  // 응답결과 content-type 직렬화/변환 , Json은 Map으로 직렬화 할수있음
                                        .block();                               // 동기화

        return response;

    } // test1 end

    // [2] 국립중앙의료원_전국 약국 정보 조회 서비스
    public Map<String,Object> test2(){
        // 1. API 주소( 공공데이터 신청한 api 요청 url )
        String url = "https://apis.data.go.kr/B552657/ErmctInsttInfoInqireService/getParmacyFullDown";
        url += "?serviceKey="+serviceKey;
        url += "&pageNo="+1;
        url += "&numOfRows="+10;
        
        // 3. 주의할점: webClient 에서 xml 타입을 String 타입으로 가져오기
        String response = webClient.get( ).uri( url ).retrieve()
                .bodyToMono(String.class) // XML 타입 --String타입 
                .block();
        // 4. String타입 -> xml 타입 변환 , 
        XmlMapper xmlMapper = new XmlMapper(); // xml매퍼 객체 생성
        // Map<String,Object> map = xmlMapper.readValue( xml문자열 , 타입명.class ); // +일반예외
        try{
            Map<String,Object> map = xmlMapper.readValue( response , Map.class );
            
            return  map;
        }catch( Exception e ){ System.out.println( e ); }
        return  null;
    } //  test2 end

    // 3. 프로젝트내 resources -> static -> 파일명.csv
    public List<Map<String,Object>> test3(){
        List<Map<String,Object>> list = new ArrayList<>();
        // 1. .csv파일 경로 , resources 이하폴더
        String fileName = "static/중소벤처기업부_벤처기업명단_20260521.csv";

        // 2. ClassPathResource 객체 이용하여 해당경로내 파일가져오기(파일객체)
        ClassPathResource resource = new ClassPathResource(fileName);

        // 3. (대용량)파일들을 바이트로읽어와서 바이트 배열저장
        try{
            byte[] bytes = resource.getInputStream().readAllBytes();

            // 4. 한글 인코딩 , EUC-KR , CP949 , UTF-8 등등
            InputStreamReader reader = new InputStreamReader(
                new java.io.ByteArrayInputStream(bytes) ,
                Charset.forName("CP949"));


            // 5. OpenCsv 이용하여 바이트들을 대입한다. 
            CSVReader csvReader = new CSVReaderBuilder(reader).build();

            // 6. 주로 첫행은 제목(행) 가져오기 (key/속성명 사용할 예정)
            String[] headers = csvReader.readNext();

            // 7. 나머지 행들은 반목문 이용하여 가져오기
            String[] values;
            while (csvReader.readNext() != null) {      // 읽어온 행에 값이 있을 때 까지 반복
                String[] value = csvReader.readNext();

                // 8.
                values = csvReader.readNext();  // 한줄씩 읽어오기
                if(values == null)break;

                // 9. 반복문 이용하여 map만들기
                Map<String,Object> row = new LinkedHashMap<>();
                for(int i = 0 ; i < headers.length ; i++){
                    row.put(headers[i] , values[i]);
                }

                // 10. list에 생성한 map 추가
                list.add(row); 
            } // 무한루프 종료 
        }catch(Exception e){System.out.println(e);}
        return list;

    
    }// test3 end

    public Map<String,Object> test4(){
        // 1. API 주소(공공데이터 신청한 API요청 URL)
        String url = "https://api.odcloud.kr/api/15122500/v1/uddi:4a955071-6339-4461-92eb-a2992c2f492e";
        url += "?page="+1;
        url += "&perPage="+10;
        url += "&serviceKey="+serviceKey;

        System.out.println(url);


        // 3. WebClient 객체 이용한 api요청하고 응답받기
        Map<String,Object> response = webClient.get()     // .http메소드명 , http get메소드
                                        .uri(url)                               // url는 http주소상에 자원(쿼리스트링)까지 포함       
                                        .retrieve()                             //요청 결과 반환 결과 수신
                                        .bodyToMono(Map.class)                  // 응답결과 content-type 직렬화/변환 , Json은 Map으로 직렬화 할수있음
                                        .block();                               // 동기화

        return response;

    } // test4 end

}
/*

     Json vs XML vs CSV
            - Json : {속성명 : 속성값 , 속성명 : 속성값}
            - XML : <속성명>속성값<속성명>
            - CSV(,쉼ㅍ구분) : 값, 값, 값, 값


    컬렉션프레임워크 : List , Set , map
        - List : 여러개 자료들을 인덱스로 구분하여 하나의 자료에 저장 
            -> [값1,값2,값3]
        
        - Set : 여러개 자료들을 인덱스없이 하나의 자료에 저장
            -> (값1,값2,값3)

        - Map : key외 value 한쌍(entry) 으로 여러쌍을 하나의  자료에 저장
            -> (속성명1:값1 , 속성명2 : 값2 )

    webclient 객체 : 스프링에서 외부 API 요청 라이브러리
        설치 : implementation 'org.springframework.boot:spring-boot-starter-webflux' 코끼리에 추가 
        객체 : WebClient webClient = WebClient.builder().build();
    클래스명.class :  특정 클래스의 타입 정보를 가져와야 할 때 사용
*/
