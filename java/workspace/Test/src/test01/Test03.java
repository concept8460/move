package test01;
// 1부터 100까지의 정수 중에서 짝수만을 더해 출력하는 for문을 작성하시오 
public class Test03 {
	public static void main(String[] args) {
/* 문법
 * 조건문 사용 
 * for문 사용 
 * 짝수의 합 변수 선언 
 * 		
 */		int sum = 0; 
		for(int i = 1; i<101; i++ ) {
			if(i%2==0) {
				sum+=i;
			}
						
		}
		System.out.println(sum);
		
		
		
		
	}
}
