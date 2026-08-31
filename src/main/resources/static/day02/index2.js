// [1] 전체 조회 
// 0. 현제 대기명단을 조회해야함
// 1. html tbody부분을 DB에서 받아와서 써내려가야됨. 
// 2. 벡엔드에 요청해야함. axios로 
// 3. 받은정보를 튜플 하나로 담아서 html에 쓰기 
async function waitingFindAll() {
    console.log("전체 조회 함수 열림. ")
    let tbody = document.querySelector(".waitingList");

    
    const results = await axios.get("http://127.0.0.1:8080/waiting/findall");
    console.log("벡엔드에 정보요청됨");
    const waitinglist = results.data;
    console.log(waitinglist);

    let html = "";

    // waitinglist에서 튜플 단위로 waiting에 받고 값들을 html에 쓰기
    for(let i = 0; i < waitinglist.length ; i++){
        let waiting = waitinglist[i];
        html += `<tr>
                    <td> ${waiting.no} </td> <td> ${waiting.phone} </td>  <td> ${waiting.people} </td> 
                    <td> <button onclick="waitingUpdate(${waiting.no})">수정</button> 
                        <button onclick="waitingDelete(${waiting.no})">삭제</button> </td> 
                </tr>`
    }
    console.log("반복문 실행완료");
    tbody.innerHTML = html;
}
waitingFindAll();


// [2] 등록함수]
async function waitingSave( ) {
    // 1. 입력받은 값 가져오기 
    const phone = document.querySelector(".phone").value;
    const people = document.querySelector(".people").value;

     // 2. axios로 벡엔드 호출 
    const result =  await axios.post(`/waiting/save?phone=${phone}&people=${people}`)

    // 3. 등록 성공 여부 
    if(result.data == true){alert("대기명단 등록 성공"); waitingFindAll();}
    else{ alert('대기명단 등록 실패')}

    // 4. 전체 조회 함수 호출 (등록 반영 보기 위해서)
}

// [3] 수정 
// 수정 버튼에 수정함수 이벤트 연결 
// 수정버튼을 누르면 no값을 벡엔드에 전달
// 수정 인원수르 입력받음
// 인원수를 벡엔드에 전달하고 true false반환
async function waitingUpdate(no) {
    // 수정해야할 정보를 입력받음
    let aaa = prompt("수정할 인원수를 입력하세요")
    const result  = await axios.put(`/waiting/update?no=${no}&people=${aaa}`)

    if(result.data == true){alert('대기명단 수정 성공'); waitingFindAll()}
    else{ alert('대기명단 수정 실패')}
}
// [4] 대기면단 삭제
async function waitingDelete(no) {
    const result = await axios.delete(`/waiting/delete?no=${no}`);
    if(result.data == true){ alert("대기명단 삭제 완료"); waitingFindAll();}
    else{alert('대기명단 삭제 실패')}
}