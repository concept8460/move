package classBasic2;
//13-3 : 클래스의 특징3(객체 생성의 틀)
public class Car {
	
	//바쿼, 제조자, 핸들, 종류, 속도, 모델명, 엔진, ...
	//필드
	String model; //모델명(제조자)       // 사용자가 만든 필드  
	String color; //색상
	int speed; //속도
	
	//메소드(행동, 행위, 기능)
	//속도 증가시키는 메소드(매개변수 o, 리턴값x 메소드 정의 => 객체.메소드명(인수);)
	void accelerate(int value) {
		// 리턴타입  메소드명 (자료형 매개변수)
		
		speed += value;//  변수 speed = 매개변수 + speed 
		System.out.println("현재 속도 : "+speed);
	}
	
	//주행 멈추는 메소드(매개변수x, 리턴값x 메소드 정의 => 객체.메소드명();)
	void stop() {         // 리턴타입X  메소드명  매개변수X
		speed = 0;  // 필드 값  초기화 
		System.out.println("주행을 멈춥니다. 속도 : "+speed);
	}
	
	//속도 감소시키는 메소드(매개변수 x, 리턴값x 메소드 정의 => 객체.메소드명();)
	//속도 감소시키는 메소드를 한 번 호출 시 마다 -5진행
	void decrease() {
		speed -= 5; // 필드값 초기화 
		if(speed < 0) {
			speed = 0;
			System.out.println("주행을 멈췄습니다.");
		}
	}
}
