package basicTask01;

import java.util.Scanner;

public class SingTask02 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int money, price;
		
		System.out.print("금액입력 : ");
		money = sc.nextInt();
		System.out.print("곡 당 가격 입력 : ");
		price = sc.nextInt();
		
		System.out.printf("%d곡을 부를 수 있으며 잔돈은 %d원 입니다", money/price, money%price);
		sc.close(); 
		
	}
}
