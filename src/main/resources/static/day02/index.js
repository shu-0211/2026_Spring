//* 
console.log("INDEX.JS열림")


// [1] 전체 조회 , function 함수명 ( 매개변수명 ){ }
async function boardFindAll(){
    console.log('boardFindAll 열림');

    // 1. 어디에 : html table 본문에 , 식별 , .클래스명 , #id명
    let tbody = document.querySelector('.boardList'); // document(html문서).query(질의/요청)Selector(선택자)

    // 2. 무엇을 ( HTTP 통신 (AXIOS) 이용한 벡엔드에게 요청) 
    // * await axios.HTTP메소드명( "HTTP주소 ") * 현재 함수명 앞에 async작성 
    // * 동기화 하는 이유 : 해당 통신 이후에 아래 코드 실행하기 위해
    // * 비동기화 ( 요청 후 응답 대기없음 ) , 동기화는 ( 요청 후 응답 대기)
    let html = "";
    const 응답결과 = await axios.get("http://127.0.0.1:8080/board/findall");
    //  { header:~~ , data:~~ , config:~~ }// data: 통신결과데이터 , 
    const 게시물리스트 = 응답결과.data;
    console.log(응답결과);
    for( let index = 0 ; index <= 게시물리스트.length-1; index++){
        const 게시물객체 = 게시물리스트 [index];
        html += `<tr>
                    <td> ${게시물객체.no} </td> <td> ${게시물객체.writer} </td> <td> ${게시물객체.content} </td> 
                    <td> 
                        <button onclick="boardUpdate(${ 게시물객체.no})"> 수정 </button> 
                        <button onclick="boardDelete(${ 게시물객체.no})"> 삭제 </button> 
                    </td> <!-- 데이터셀(한칸)-->
                </tr>`   //  ` 벡틱이란 `과 `사이에 문자열과 문자열 사이에 ${} 이용하여 변수대입을 가능하게 함. 
    }// for end
    // axios.HTTP메소드명("HTTP주소")

    // 3. 출력 , <마크업> inner </마크업.
    tbody.innerHTML  = html;
    
} // f end 
boardFindAll();


// [2] 등록
async function boardSave(){   // 동기화함수 async
    // 1. 입력받은 값 가져오기    .value : 입력상자에 입력된 값 반환 속성
    const content =  document.querySelector(".content").value;
    const writer =  document.querySelector(".writer").value;

    // 2. 저장 : axios 이용하여 벡엔드에게 저장 요청하고 응답 받기 
    // await axios.http 메소드 ( "주소" ) , 도메인 생략 가능 
    const response = await axios.post( `/board/save?content=${content}&writer=${writer}` );
   
     // 명세서에 post의 반환값을 boolean으로 작성 하였기 때문에 
    // 3. 결과 출력 
    if(response.data == true ){alert('저장 성공'); boardFindAll();}
    else{ alert('저장 실패');} 
    

} // f end

//[3]  수정
async function boardUpdate(no) {
    // 1. 수정할 새로운 내용을 입력받기 prompt
    const content = prompt('수정할 내용');

    // 2. 수정처리 : axios 이용하여  벡엔드에게 수정 요청/응답
    const response = await axios.put(`/board/update?no=${no}&content=${content}`)

    // 3. 결과 
    if( response.data == true ){
        alert('수정 성공');
        boardFindAll();
    } else{ alert('수정 실패 ')}
}

// [4] 삭제
async function boardDelete(no) {
    // 삭제할 번호 입력받기 -> 버튼으로 전달됨. 
    const response = await axios.delete(`/board/delete?no=${no}`);

    if(response.data ==  true){alert('삭제 성공'); boardFindAll();}
    else{ alert('삭제 실패')}
}