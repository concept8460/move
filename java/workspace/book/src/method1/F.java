package method1;
//6. 두 정수를 매개변수로 받아 큰 수를 출력하는 메소드 작성하기
public class F {
	public static void main(String[] args) {
		
		print(1, 4);
	}
	
	static void print(int a , int b) {
		if(a>b) {
			System.out.println("큰 수는"+a+"입니다");
		}else if (b>a) {
				System.out.println("큰 수는"+b+"입니다");
		} else {
			System.out.println("a와b는 같습니다");
		}
	}
	
}
