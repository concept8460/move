package controlStatement;
// for문 연습(for문만 사용)
public class Task01 {
	public static void main(String[] args) {
		//1. 100부터 1까지 출력(tab키로 띄어쓰기로 출력)
		//로직구성
		//for문 int i = 100;
		//		i > 0;
		//		i--
		//		print(i+"\t");
		
		for(int i = 100; i > 0; i--) {
			System.out.print(i+"\t");
		}
		System.out.println();
		
		//2. 구구단 3단만 출력(3*1 ~ 3*9까지)
		//로직구성
		//for문 int i = 1;
		//		i < 10;
		//		i++;
		//		syso(3*i)
		for(int i = 1; i < 10; i++) {
			System.out.println("3 X "+i+" = "+(3*i));
		}
		
		//3. A ~ F 출력 (단, 초기식 char i = 'A'로 시작)
		//로직구성
		//for문 char i = 'A';
		//		i <= 'F';
		//		i++;
		// 		syso(i)
		for(char i = 'A'; i <= 'F';i++) {
			System.out.print(i+" ");
		}
		System.out.println();
		
		//4. A ~ F 출력 (단, 초기식 int i = 0 로 시작)
		//로직구성
		//for문 int i = 0;
		//		i < 6;
		//		i++;
		// 		syso(i)
		for(int i = 0; i < 6; i++) {
			System.out.printf("%c ", i+65);
		}
		System.out.println();
		
		//5. aBcDeFgHiJkLmNoPqRsTuVwXyZ 출력
		//로직구성
		//for문 int i = 1;
		//		i < 27;
		//		i++;
		//i%2 == 1 => 홀수번째 => 소문자로 출력
		//i%2 == 0 => 짝수번째 => 대문자로 출력
		for(int i = 1; i < 27; i++) {
			if(i%2==1) {
				System.out.printf("%c", i+96);
			}else {
				System.out.printf("%c", i+64);
				
			}
		}
	}
}
