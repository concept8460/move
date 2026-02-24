package method1;
//2. 하나의 정수를 매개변수로 받아 짝수인지 홀수인지 출력하는 메소드 작성하기
public class B {
	public static void main(String[] args) {
		
	evenNum(2);
		
	}
	
	
	static void evenNum(int num) {
		if(num%2==0) {
			System.out.println("짝수입니다");
		} else {
			System.out.println("홀수입니다");
		}
		
	}
	
	
}
