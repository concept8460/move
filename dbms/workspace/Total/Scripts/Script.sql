/*### 1번
모든 직원의 이름(이름+성), 급여, 커미션, **커미션을 포함한 연봉**을
총보상이라는 별칭으로 출력하시오.
(단, 커미션이 NULL이면 0으로 처리)
 */

SELECT * FROM hr.employees;
SELECT First_name || ' '  ||LAST_name 이름 , salary  급여 , 
commission_pct 커미션 , 12*salary+(nvl (commision_pct , 0)*salary*12) 총보상 
FROM hr.employees; 
-- commision_pct 가 null일 경우 0 값으로 넣겠다 




