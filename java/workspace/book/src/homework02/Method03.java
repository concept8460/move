package homework02;
// 학생 3명의 수학점수, 국어점수, 영어점수를 받아 평균을 구하여
// 각 학생별 학점 구하기 
public class Method03 {
	
	 int math;
	 int grammer;
	 int english;
	
	
	
	public Method03(int math, int grammer, int english) {
		super();
		this.math = math;
		this.grammer = grammer;
		this.english = english;
	}



	String  getGrade() {
		int total  = math+grammer+english;
		int avg = total/3;
		
		if(avg>=95) {
			return "A+";
		} else if(avg>=90) {
			return "A";
		}else if (avg>=85) {
			return "B+";
		}else if(avg>=80) {
			return "B";
		}else if(avg>=75) {
			return "C+";
		}else if(avg>=70) {
			return "C";
		}else {
			return "F";
					
		}
		
		
		
	}
}
