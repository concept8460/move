package method;
//2번 : 메소드 사용이유2(높은 재사용성)
public class Methodbasic02 {
	public static void main(String[] args) {
		//동일한 로직을 구현하기 위해 새롭게 코드를 작성할 필요없이
		//이미 작성된 메소드를 호출하면 된다
		//작성된 코드의 재사용성을 높일 수 있다
		
		Methodbasic02 m = new Methodbasic02(); // 객체 생성이유 =  calculateArea 가 메모리에 올라가지 않은 상태
		
		System.out.println("첫번째 직사각형의 면적 : "+m.calculateArea(5, 10));// 반환값과 매개변수가 존재하는 메소드호출
		System.out.println("두번째 직사각형의 면적 : "+m.calculateArea(20, 100));
	}
	
	int calculateArea(int width, int height) { // 리턴타입 메소드명 (정수형 타입 매개변수 2개)
		return width*height; // 반환 값 
	}
}
