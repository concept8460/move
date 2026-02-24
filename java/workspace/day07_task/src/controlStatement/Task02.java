package controlStatement;
//while문 연습(while문만 사용)
public class Task02 {
	public static void main(String[] args) {
		//1. 100부터 1까지 출력(tab키로 띄어쓰기로 출력)
		int num1 = 100;
		while(num1 > 0) {
			System.out.print(num1+"\t");
			num1--;
		}
		System.out.println();
		
		//2. 구구단 3단만 출력(3*1 ~ 3*9까지)
		int num2 = 1;
		while(num2<10) {
			System.out.println("3 X "+num2+" = "+(3*num2));
			num2++;
		}
		
		//3. A ~ F 출력 (단, 초기식 char i = 'A'로 시작)
		char i = 'A';
		while(i <= 'F') {
			System.out.printf("%c", i);
			i++;
		}
		System.out.println();
		
		//4. A ~ F 출력 (단, 초기식 int i = 0 로 시작)
		int ii = 0;
		while(ii < 6) {
			System.out.printf("%c", ii+65);
			ii++;
		}
		System.out.println();
		
		
		//5. aBcDeFgHiJkLmNoPqRsTuVwXyZ 출력
		int num3 = 1;
		while(num3 < 27) {
			if(num3%2==0) {
				System.out.printf("%c", num3+64);
				num3++;
			}else {
				System.out.printf("%c", num3+96);
				num3++;
			}
		}
		System.out.println();
		
	}
}
