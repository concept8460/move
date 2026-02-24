package method1;
//8. 문자열과 정수 하나를 매개변수로 받아 문자열을 정수만큼 반복 출력하는 메소드 작성하기
public class H {
	public static void main(String[] args) {
		repeat("a", 4
				);
	}
	
	
	static void repeat(String a , int b) {
		for(int i = 0; i<b; i++) {
			System.out.println(a);
		}
	}
	
}
