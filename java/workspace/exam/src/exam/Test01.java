package exam;
/*
문제 7. 아래 출력 결과와 같도록 구구단을 2단부터 9단까지 출력하시오.
[조건]

- 출력 형식은 반드시 i × j = (i * j) 형식을 유지할 것
- i와 j의 순서는 변경하지 말 것
- i는 단으로 사용 j는 곱으로 사용할 것
 
 */
public class Test01 {
public static void main(String[] args) {
	
	 for (int i = 2; i <= 9; i++) {
		 
         for (int  j = 1; j <= 9; ) {
        	 
             System.out.printf("%d x %d = %-2d ", i, j, i * j);
             
         }
        
         System.out.println();
     }
 }

}

