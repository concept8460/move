package method1;
//5. 정수 배열을 매개변수로 받아 배열의 모든 요소를 출력하는 메소드 작성하기
public class E {
	public static void main(String[] args) {
		int [] arr = {1,2,3,4,5};
		print(arr);
	}
	
	static void print(int []arr) {
		
		for(int num : arr) {
				System.out.println(num);
		}
	}
}
