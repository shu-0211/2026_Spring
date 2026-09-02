drop DATABASE if EXISTS mydb0902;
create DATABASE mydb0902;
use mydb0902;

create table exam(
    eno int AUTO_INCREMENT PRIMARY KEY,
    ename VARCHAR(255)
);

insert into exam (ename) VALUES ('유재석');
insert into exam (ename) VALUES ('강호동');
insert into exam (ename) VALUES ('신동엽');