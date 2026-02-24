package assignment;
//### 1. 두 정수를 매개변수로 받아 **합을 출력하는 메소드** 작성하기
//- 반환값 없음 (void)
public class Method1 {
	public static void main(String[] args) {
		 
		Method1 total = new Method1(); // 클래스명 객체명 = new(연산자) 생성자
	    total.add(10, 20);							   // Method8은 참조형타입을 의미한다  class = 설계도 Method8로 만든 객체만 total 변수에 담겠다 
									   // 객체를 만들기 위한 조건 = 생성자 , 설계도(class) , 충분한 heap 메모리 공간 
									   // 기본 생성자는 자바 컴파일러가 생성함 
	}
	
	void add(int num1 ,int num2) {
		System.out.println(num1 + "+"+ num2 + "="+ (num1+num2));
		
		
	}
	
	
	
}
