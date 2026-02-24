package forTest;
//3번 : for문과 기타 제어문(break, continue)
public class ForTest03 {
	public static void main(String[] args) {
		//for문과 break문
//		for(int i = 1; i < 11; i++) {
//			if(i == 5) {
//				break;
//			}
//			System.out.println(i);
//		}
		
		//for문과 break문
//		for(int i = 1; i < 3; i++) {
//			if(i == 1) {
//				continue;
//			}
//			System.out.println(i);
//		}
		
		//1~10까지 중 홀수일 때만 출력
		//for문과 조건문
		//for문과 조건문 + 기타제어문
		
		for(int i = 1;i<11;i+=2) {
			System.out.println(i);
		}
		
		for(int i = 1; i< 11;i++) {
			if(i%2==0) {
				continue;
			}
			System.out.println(i);
		}
		
		
	}
}
