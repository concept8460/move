package method;
//4번 : 메소드 오버로딩1
public class MethodOverloading01 {
	public static void main(String[] args) {
		MethodOverloading01 m = new MethodOverloading01(); // 객체생성
		m.addInt(10, 20); // 매개변수 O 리턴값 X  addInt메소드 호출 
		m.addDouble(10.5, 20.5); // 매개변수 O 리턴값 X  addDouble 메소드 호출 
	}
	
	//메소드 오버로딩 전  
//	메소드 오버로딩이란 = 메소드명이 동일하고 순서,타입, 개수가 다른 매개변수를 사용하는 것
	void addInt(int num1, int num2) {                
		System.out.println(num1+num2);
	}
	
	void addDouble(double num1, double num2) {
		System.out.println(num1+num2);
	}
	
}
