package classBasic2;
//11-2 : 클래스 특징1(사용자 정의 타입이다)
public class StudentMain {
	public static void main(String[] args) {
		//자료형 변수명 = 값;
		//클래스명 참조변수(객체) = new 클래스명();
		Student st1 = new Student(); // Student 클래스를 사용하기 위한 객체 생성 
		System.out.println(st1); //classBasic2.Student@5305068a
		
		st1.name = "홍길동";      // st1객체 안에 필드 name 값 재할당 
		st1.age = 17;   		// st1 객체 안에 필드 age 값 재할당 
		st1.gpa = 4.5;			// st1 객체 안에 필드 gpa 값 재할당 
		
		System.out.println("이름 : "+st1.name); //st1 객체 안에 필드값 출력 
		System.out.println("나이 : "+st1.age);  // st1 객체 안에 필드값 출력
		System.out.println("학점 : "+st1.gpa);  // st1 객체 안에 필드값 출력 
		
		Student st2 = new Student(); // st2 객체 생성 
		System.out.println(st1); //classBasic2.Student@5305068a
		// st1 객체의 시작 주소값 
		System.out.println("이름 : "+st2.name); //  st2 객체 안에 name 필드값 출력 기본생성자라 기본값 나옴 
		System.out.println("나이 : "+st2.age); // st2 객체 안에 age필드값 출력 
		System.out.println("학점 : "+st2.gpa); // st2 객체 안에 gpa 필드 값 출력
		
	}
}
