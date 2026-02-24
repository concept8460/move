package method1;
//4. 정수 하나를 매개변수로 받아 1부터 해당 정수까지 출력하는 메소드 작성하기
public class D {
	
	public static void main(String[] args) {
		print(4);
	}
	
	
	static void print(int num) {
		for(int i = 1; i<=num; i++ ) {
			System.out.println(i);
		}
	}
	
	
}
