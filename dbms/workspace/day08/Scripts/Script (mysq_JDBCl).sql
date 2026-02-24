

show databases;


create database test;

show databases;

use test;

create table tbl_mem(
	mem_id bigint auto_increment,
	mem_name varchar(100) not null,
	mem_email varchar(100),
	mem_created_at datetime default current_timestamp,
	constraint pk_mem primary key(mem_id)
);

select * from tbl_mem;

alter table tbl_mem
add mem_phone varchar2(20);
select * from tbl_mem;

-- 컬럼 수정(modify)
alter table tbl_mem
modify mem_name varchar(200);

alter table tbl_mem
modify mem_email varchar(100) not null;

--default 변경
alter table tbl_mem
modify mem_email varchar(100) default 'noemail@test.com';

-- 6) 테이블 이름 변경
rename table TBL_MEM to TBL_MEMBERS;

select * from TBL_MEMBER;




alter table TBL_MEMBER
drop primary key;
