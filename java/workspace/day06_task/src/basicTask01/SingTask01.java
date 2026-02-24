package basicTask01;

import java.util.Scanner;

public class SingTask01 {
	public static void main(String[] args) {
//		★ 문제1
//		한 곡당 300원인 코인 노래방이다.
//		사용자로부터 금액을 입력받아 부를 수 있는 곡 수와 잔돈을 출력하는 프로그램 작성하기
//
//		[입력 예시]
//		금액입력 : 1000
//
//		[출력 예시]
//		3곡을 부를 수 있으며 잔돈은 100원입니다
		
		
		Scanner sc = new Scanner(System.in);
		int money;
		final int PRICE = 300;
		
		System.out.print("금액입력 : ");
		money = sc.nextInt();
		
		System.out.printf("%d곡을 부를 수 있으며 잔돈은 %d원 입니다", money/PRICE, money%PRICE);
		sc.close(); 
	}
}
