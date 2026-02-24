-- 오라클
-- 1. 테이블 생성
-- tbl_mem
CREATE TABLE tbl_mem(
   mem_id NUMBER,
   mem_name varchar2(100) NOT null,
   mem_email varchar2(100),
   mem_created_at DATE DEFAULT sysdate,
   CONSTRAINT pk_mem PRIMARY KEY(mem_id)
);

SELECT * FROM tbl_mem;

-- 시퀀스 생성
CREATE SEQUENCE seq_mem;

-- INSERT 
INSERT INTO TBL_MEM
VALUES(SEQ_MEM.NEXTVAL, '짱구', 'gu@test.com', sysdate);

INSERT INTO TBL_MEM(MEM_ID, MEM_NAME, MEM_EMAIL)
VALUES(SEQ_MEM.NEXTVAL, '철수', 'su@test.com');

-- 삽입된 데이터 확인
SELECT * FROM tbl_mem;

-- 3) 컬럼 이름 변경(RENAME)
ALTER TABLE tbl_mem
RENAME COLUMN mem_name TO user_name;

-- 4) 컬럼 삭제(DROP)
ALTER TABLE TBL_MEM 
DROP COLUMN mem_phone;

-- 5) 여러 컬럼 한번에 변경
ALTER TABLE TBL_MEM
ADD (
   MEM_PHONE VARCHAR2(100),
   MEM_ADDR VARCHAR2(100),
   MEM_BIRTH DATE
);

SELECT * FROM TBL_MEM;

ALTER TABLE TBL_MEM RENAME TO TBL_MEMBER;

7)제약조건 삭제


