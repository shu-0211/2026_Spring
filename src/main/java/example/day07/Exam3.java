package example.day07;

import java.util.Comparator;
import java.util.List;

import org.w3c.dom.ls.LSOutput;

public class Exam3 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        // 1. 켈렉션(List/Set/Map) 순회
            // 1) 일반 for문
            for(int i = 0 ; i < numbers.size() -1; i++){
                System.out.println(numbers.get(i));
            }

            // 2) 향상된 for문 
            for(Integer data : numbers){System.out.println(data);}
            
            // 3) forEach
            numbers.forEach((number)->{System.out.println(number);});


        // 2. 스트림 API , 리스트 객체.stream().중간연산1().중간연산2().최종연산();
            // 1) stream().forEach( (순회변수명) -> { 실행문 } ); , return 없는 단순 순회 제공
            numbers.stream().forEach((data) -> {System.out.println(data);} );

            // 2) stream().map((순회변수명) -> {return 값; }) . 최종연산;
            List<Integer> newList = numbers.stream().map((data)->{return data;}).toList();

            // 3) stream().filter( (순회변수명) -> {return 조건식;} ).최종연산();
            List<Integer> newList2 = numbers.stream().filter((data) -> { return data % 2 == 0 ;}).toList();
            System.out.println(newList2); // [2,4,6,8,10]

            // 4) stream().sorted.최종연산(); 오름차순 정렬 , Comparator.reverseorder( ) 내림차순 정렬
            List<Integer> newList3 = numbers.stream().sorted(  Comparator.reverseOrder()  ).toList();
            System.out.println(newList3);

            // 5) stream().disstinct().최종연산(); 중복제거 , 
            List<Integer> newList4 = numbers.stream().distinct().limit(3).toList();
            System.out.println(newList4);

            // 6) 중간연산은 여러번가능 , 최종연산은 1번 가능
            List<Integer> newList5 = numbers.stream()
                                    .distinct()                             // 중복제거 (중간연산)
                                    .filter( (x) -> { return x % 2 ==0; }) // 조건식 (중간연산)
                                    .map((x) -> { return x;} )              // 반환  (중간연산)
                                    .sorted( Comparator.reverseOrder() )    // 정렬 (중간연산)
                                    .limit( 3 )                     // 반환개수제한 (중간연산)
                                    .toList();                              // 리스트로 반환 (최종연산)

        System.out.println( newList5 ); // [10, 8, 6]
            // *) JPA 에서 Entity <--> DTO 변환 과정

            // 스트림이란? 컬렉션(리스트) 인스턴스를 흐름단위로 중간연산과 최종연산 제공 API(미리만든 클래스 / 메소드)
            // 메소드레퍼런스API : 미리 만들어진 메소드들을 간편하게 호출하는 방법 제공 API 

            System.out.println("메소드호출 정석");
            // System.out::println("메소드호출 레퍼런스방식");
    }
}
