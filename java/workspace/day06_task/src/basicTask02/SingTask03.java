package basicTask02;

import java.util.Scanner;

public class SingTask03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int money, price;
		
		System.out.print("금액입력 : ");
		money = sc.nextInt();
		System.out.print("곡 당 가격 입력 : ");
		price = sc.nextInt();
		
		System.out.printf("입력한 금액은 %d원입니다.\n", money);
		if(money < price) {
			System.out.printf("곡 당 가격은 %d원으로 %d원이 부족하여 노래를 부를 수 없습니다\n", price, price-money);
		}else {
			System.out.printf("%d곡을 부를 수 있으며 잔돈은 %d원 입니다\n", money/price, money%price);
		}
		sc.close(); 
	}
}
