package whileTest;

import java.util.Scanner;

public class WhileTest03 {
	public static void main(String[] args) {
		//2개의 정수를 입력 받아서 두 정수의 합을 출력
		//종료할지 계속 반복할지를 입력하여 프로그램 진행을 확인(0이면 종료, 1이면 반복)
		
		//while문, Scanner 클래스, 조건문, 정수형 변수, 산술연산자(+), 기타제어문, 출력메소드, 입력메소드
		// 관계연산자(==)
		
		Scanner sc = new Scanner(System.in);
		int num1, num2, check;
		
		while(true) {
			System.out.print("정수1 입력 : ");
			num1 = sc.nextInt();
			System.out.print("정수2 입력 : ");
			num2 = sc.nextInt();
			
			System.out.println("합 : "+(num1+num2));
			
			System.out.print("종료하시겠습니까? (0이면 종료, 1이면 반복) : ");
			check = sc.nextInt();
			
			if(check==0) {
				System.out.println("종료합니다");
				break;
			}
		}
		sc.close();
		
		//로직구성
		//정수1 입력 메시지 출력
		//정수1을 입력 받아서 정수형 변수 num1에 저장
		//정수2 입력 메시지 출력
		//정수2을 입력 받아서 정수형 변수 num2에 저장
		//입력받은 두 수의 합을 정수형 변수 sum에 저장
		//sum 출력
		//종료의사 확인 메시지 출력 -> 0 이면 종료, 1이면 계속 반복
		//종료의사로 받은(0과 1) 값을 정수형 변수 choice에 저장
		//if문 사용 : choice에 저장된 값이 0이라면 break문을 사용해 즉시종료
		
	}
}
