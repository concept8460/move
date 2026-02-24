package method;
//8번 : Call by Value
public class CallByValue { 
	public static void main(String[] args) {
		int num = 10;       // 기본자료형 정수타입 num이라는 변수 선언 및 초기화    
		System.out.println("main메소드에서의 num의 값 : "+num); // 출력  결과값 = 10
		modifyNum(num); // modifyNum 메소드에 매개변수 num  인수 10    메소드 호출 
						// modifyNum 메소드 출력   출력 값 = 10 ;
						// num변수에 값 20 대입 후 출력  출력 값 = 20;
		System.out.println("main메소드에서의 num의 값 : "+num);
						
		// 출력이 끝난 후 modifyNum 메소드가 stack 영역에서 빠지고 main에서 값 출력   출력 결과값= 10 
		// 원본 데이터는 그대로 따라서 deep copy
	}
	
	static void modifyNum(int num) {
		System.out.println("modifyNum메소드에서의 num의 값 : "+num);
		num = 20;
		System.out.println("modifyNum메소드에서의 num의 값 : "+num);
	}
	
	//값 자체가 복사되므로 메소드 내부에서 변경한 값이 원본에 영향을 끼치지 않는다
	
}
