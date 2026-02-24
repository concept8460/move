package assignment;
//2. 하나의 정수를 매개변수로 받아 짝수인지 홀수인지 출력하는 메소드 작성하기
public class Method2 {
	public static void main(String[] args) {
		Method2 m2 = new Method2();         // Method2 설계도를 바탕으로 객체 m2 를 만들어라 
		m2.check(10);  // 참조변수 안에 check 라는 메소드 안에 인수 10  
					   // m2 는 객체 
					   
	}
	
	void check(int num) {
		System.out.println(num%2 ==0 ? "짝수입니다": "홀수입니다");
	}
	
	
	
	
	
	
	
	
}
