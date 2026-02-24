--JSP 테이블 생성
SELECT * FROM TBL_USER;

CREATE TABLE TBL_USER(
	user_number NUMBER,
	user_id varchar2(50) NOT NULL,
	user_pw varchar2(100) NOT NULL,
	user_name varchar2(100) NOT NULL,
	user_email varchar2(100),
	CONSTRAINT pk_user PRIMARY key(user_number)
);