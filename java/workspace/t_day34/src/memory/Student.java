package memory;

public class Student {
	 private String name;
	 private int korean;
	 private int english;
	 private int math;
	
	public Student(String name, int korean, int english, int math) {
		super();
		this.name = name;
		
		if(korean<0 || korean >100) {
			this.korean = 0;
			
		}else {
			this.korean = korean;
		}
		
		if(english<0 || english > 100) {
			this.english = 0;
		}else {
			this.english = english;
		}
		
		if(math<0 || math > 100) {
			this.math = 0;
		}else {
			this.math = math;
		}
				
	} // 생성자 끝
	
	int getTotal() {
		return korean + english + math;
	}
	
	double getAverage() {
		return (korean+english +math)/3.0; 
	}
	
	String getGrade() {
		int avg = (korean+english+math)/3;
		if(avg >= 90) {
			return "우수";
		} else {
			return "일반";
					}
	}
	toString() {
		
	}
}
