package assignment;
//문자열을 매개변수로 받아 그 문자열을 그대로 출력하는 메소드 작성하기
public class Method3 {
public static void main(String[] args) {
	
	Method3 mt3 = new Method3();   // 빈공간 할당 
	mt3.print("홍길동");  // 참조변수안에 print 메소드를 실행
					    // new가 시작주소값을 가져오고 저장공간 할당 
}						// 생성자 Method3()은  필드 값을 초기화하여 객체의 상태를 설정 
						// 필드(속성)을  바탕으로 객체 생성 
						
    void print(String name) {
    	System.out.println(name);
    }




}
