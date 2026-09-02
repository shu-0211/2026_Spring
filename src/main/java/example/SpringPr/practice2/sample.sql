drop DATABASE if EXISTS mydb0902;
create DATABASE mydb0902;
use mydb0902;

create table board(
    no int AUTO_INCREMENT PRIMARY KEY,
    content VARCHAR(255),
    writer VARCHAR(255)
);

INSERT INTO board (content, writer) VALUES ('오늘 날씨가 좋네요', '강호동'), 
('스프링 공부 중입니다', '신동엽'), 
('게시판 테스트 글입니다', '이수근');