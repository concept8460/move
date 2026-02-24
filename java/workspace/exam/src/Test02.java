//8. 문자열과 정수 하나를 매개변수로 받아 문자열을 정수만큼 반복 출력하는 메소드 작성하기
public class Test02 {
	public static void main(String[] args) {
		
		Test02 mt = new Test02();
		
		mt.print(4,"주환");
		
		
	}
	
	
	
	void print(int count,String name) {
		for(int i = 1; i<=count; i++ ) {
			  System.out.println(name);
		}
	}
	
	
	
}
