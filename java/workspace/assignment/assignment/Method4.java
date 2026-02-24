package assignment;
//정수 하나를 매개변수로 받아 1부터 해당 정수까지 출력하는 메소드 작성하기
public class Method4 {

	public static void main(String[] args) {
		Method4 mt4 = new Method4();  // 객체 생성 조건 = 생성자 , 충분한 heap 공간, class(설계도)
		// 참조타입 참조변수 대입연산자 연산자 생성자 
		// mt4 는 객체가 아님 stack영역에 있기 때문에 정확히는 참조변수가 맞다  객체는 heap 에 있음 
		
		mt4.print(10);
		
		
		
		
	}
	
	void print(int num) {
		for(int i = 1; i<= num; i++) {
			System.out.println(i);
		}
	}
	
}
