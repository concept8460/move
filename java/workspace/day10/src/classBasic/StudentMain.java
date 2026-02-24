package classBasic;
//10-2번 : Student 클래스의 객체를 만들 클래스
public class StudentMain {  // StudentMain 클래스 
	public static void main(String[] args) { // 메인메소드 
		
		Student st1 = new Student(); // 객체 생성  
		// 객체 생성이유 = Student클래스를 사용하기 위해  
		System.out.println(st1); //classBasic.Student@5305068a
		// st1 = Student 클래스의 시작 주소 값 = 객체 
		Student st2 = new Student(); // 
		System.out.println(st2); //classBasic.Student@1f32e575
		// st2 와 st1 의 주소값이 다르다 = 한 클래스에 여러개의 객채 생성이 가능하다 
		
		System.out.println(st1.name); // st1 객체 안에 필드를 나타냄 
		System.out.println(st1.math); // st1 객체 안에 필드 math 
		System.out.println(st1.avg);  // st1 객체 안에 필드 avg 
		
		st1.name = "김재형";   // 필드 값 초기화 
		System.out.println(st1.name); // "김재형" 결과 출력 
		System.out.println(st2.name); // st2 객체 안에 필드 name 
		// 결과값 = 필드를 생성했지만 값을 초기화 하지 않으면 자바 컴파일러에서 기본값을 넣어줌 
	}
}
