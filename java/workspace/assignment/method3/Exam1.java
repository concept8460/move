package method3;
//정수 하나를 매개변수로 받아 짝수이면서 3의 배수인지 여부를 반환하기
/*  로직 
  매개변수 %2 == 0이고 %3==0 을 동시에 만족시키는 기능을 하는 메소드 
  조건문 if 을 사용하여 기능 생성 
  반환값 boolean  


*/
public class Exam1 {
 public static  void main(String[] args) { // static 객체 없이 사용 가능 
	
	 
	 Exam1 ex = new Exam1();
	 System.out.println(ex.prove(5));
}
 
 
 boolean prove(int num) {
	 if(num%2==0 && num%3==0) {
		 return true;
	 } else {
		 return false;
	 }
 }
 
 
 
}
