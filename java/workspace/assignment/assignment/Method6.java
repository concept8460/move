package assignment;
//두 정수를 매개변수로 받아 큰 수를 출력하는 메소드 작성하기
public class Method6 {
		public static void main(String[] args) {
			
			Method6 mt6 = new Method6();  
			        mt6.print(10, 20);
		}
		
		
		void print(int num1 , int num2) {  // 인스턴스 메소드 = 객체를 필요로하는 메소드 
										   // 따라서 인스턴스 메소드를 사용하기 위해서는 객체를 생성해야하며 
				if(num1>num2) {            
					System.out.println(num1); 
				
				}else {
					System.out.println(num2);
				}
			
			
			
		}
		
		
		
		
		
}
