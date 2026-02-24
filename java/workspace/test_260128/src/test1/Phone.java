package test1;

public class Phone {
	String brand;
	int	series;
	String color= "검정색";
	
	Phone(String b, int s , String c) {
		brand = b; 
		series = s;
		color = c; 
	}
	
	void phoneInfo () {
		System.out.println(color + " "+ brand + " "+series);
	}
	
	
	
}
