package task;

public class Product {
	//상품관리 프로그램
    //Product 클래스

	//   필드
	String name;
	int price;
	
//  생성자
//  모든 필드의 값을 받는 생성자 1개
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
    //   메소드
	void printInfo() {
//      필드의 값 출력 예시 => 000의 가격은 000원입니다
		System.out.println(this.name+"의 가격은 "+this.price+"원입니다");
	}
}
