package test1;

public class Practice {
	public static void main(String[] args) {
		Computer computer1 = new Computer("삼송");
		computer1.logo();
	}
}
class Computer {
	String brand;
	
	Computer(String name){
		
		name = name;
	}
	void logo() {
		System.out.println("사랑해요"+ brand);
	}
}
