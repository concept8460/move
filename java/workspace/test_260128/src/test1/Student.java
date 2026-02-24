
package test1;

public class Student {
String name; 
int age;
int studentID;     // 필드 선언





public Student(String user, int age, int studentID) {
	
	this.name = name; // 필드로 쓰인 경우 
	//  this = 객체 자기 자신을 의미하며 name이라는 값을 객체자기자신의 필드로 저장하겠다
	age = age;// 여기서는 매개변수 
	studentID = studentID; // 매개변수로 쓰인 경우                
	System.out.println("일반 : " + name+", "+age+ " "+ studentID);
	System.out.println("this. : " + this.name+", "+this.age+ " "+this.studentID);
	// this 를 사용하는 이유는 필드와 매개변수를 구분하기 위함이다 
	// 우선순위 매개변수 > 필드보다 높기 때문에 
}

	void makeInfo(String a ,int b , int c) {
		System.out.println(a + "님은"+b+"살 이고  학생 아이디는 "+ c +"입니다");
	}

}
