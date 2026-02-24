
package basicTask02;

import java.util.Scanner;

public class SingTask04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int money;
		
		final int DRINK = 100, PRICE = 200;
		
		System.out.print("금액입력 : ");
		money = sc.nextInt();
		
		if(money < PRICE) {
			System.out.printf("곡 당 가격은 %d원으로 %d원이 부족하여 노래를 부를 수 없습니다", PRICE, PRICE-money);
		}else {
			System.out.printf("%d곡을 부를 수 있으며 잔돈은 %d원 입니다\n", money/PRICE, money%PRICE);
			System.out.printf("음료를 마시고 싶으면 %d곡을 부를 수 있으며 잔돈은 %d원입니다\n", (money-DRINK)/PRICE, (money-DRINK)%PRICE);
		}
		sc.close();
	}
}
