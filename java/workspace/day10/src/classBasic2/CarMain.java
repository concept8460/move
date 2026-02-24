package classBasic2;
//13-2 : 클래스의 특징3(객체 생성의 틀)
//Car 클래스의 객체 생성할 클래스
public class CarMain {
	public static void main(String[] args) {
		
		//객체화(인스턴스화)
		Car myCar = new Car(); // CarMain 에서 Car클래스를 사용하기 위해 객체 선언 
		
		myCar.model = "Tesla Model X"; // 
		myCar.color = "red";
		myCar.speed = 200;
		
		System.out.println("모델명 : "+myCar.model);
		System.out.println("색상 : "+myCar.color);
		System.out.println("현재 속도 : "+myCar.speed);
		
		//매개변수 o, 리턴값x 메소드 호출 => 객체명.메소드명(인수);
		myCar.accelerate(50);  // 메소드 호출 부분 인수 값 50  결과값:250 
		
		//운행중지
		myCar.stop(); // 리턴값이 없고 매개변수가 없는 stop 메소드 호출 
		myCar.accelerate(10); // 리턴값이 없고 인수값 10인  가속 메소드 호출 
		
		//속도 감소 
		myCar.decrease();  // 리턴값이 없고 매개변수가 없는 감소 메소드 호출 
		
	}
}
