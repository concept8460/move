package classBasic2;
//12-1 : 클래스의 특징2(연관성 있는 데이터와 기능을 한 곳에 통합)
public class Rectangle {
	//직사각형 정보와 관련된 기능
	//필드
	int width; //너비           // 필드 선언 
	int height; //높이          // 필드선언 
	
	//메소드
	//넓이를 계산하는 메소드 정의(매개변수x, 리턴값o)
	int getArea() {                          // 리턴값이 정수형인 경우 리턴타입은 int 형 
		return width*height;			     // 리턴값 = 너비 X 높이 					
	}
	
	//둘레를 계산하는 메소드 정의(매개변수x, 리턴값x)
	void getPerimeter() {                      // 리턴값이 없는 둘레계산 메소드 
		System.out.println((width+height)*2);  
	}
	
}
