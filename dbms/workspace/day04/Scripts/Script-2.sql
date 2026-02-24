                    -- 3번 : 관계를 맺은 테이블의 DML

SELECT * FROM tbl_phone;
SELECT * FROM tbl_case;

-- 관계를 맺은 테이블이 있을 때 자식 테이블의 값은 부모테이블의 값을 참조하기 때문에
-- 항상 부모 테이블에 데이터가 먼저 들어가야한다
-- PHONE 테이블이 부모이므로 PHONE에 먼저 데이터를 넣어야한다

INSERT INTO TBL_PHONE
--VALUES(10, 'white', '1', 100, to_date('2026-01-29', 'yyyy-mm-dd'), NULL);
--VALUES(20, 'black', '1', 120, to_date('2026-01-29', 'yyyy-mm-dd'), null);
values(30, 'black', '1', 130, sysdate-10, null);

INSERT INTO TBL_CASE 
--VALUES (1, '투명', 5000, 1); -- TBL_PHONE 테이블에 1이라는 값이 없기 때문에 오류 발생
--VALUES(1, '투명', 50, 10);
--VALUES(2, '빨강', 50, 10);
--VALUES(3, '초록', 50, 10);
VALUES(4, '보라', 50, 20);

SELECT * FROM TBL_PHONE;
SELECT * FROM TBL_CASE;                                                             