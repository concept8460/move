package oper;

import java.util.Scanner;

public class OperTask01 {
	public static void main(String[] args) {
		//로직 구성
		
		//물건값, 지불금액, 거스름돈에 값을 저장할 정수형 변수 선언
		//Scanner 클래스 + import
		//물건값을 입력 메시지 출력
		//물건값 변수에 nextInt() 통해 정수로 저장
		//지불금액 입력 메시지 출력
		//지불금액 변수에 nextInt() 통해 정수로 저장
		//지불금액-물건값 을 값을 거스름돈 변수에 저장
		//거스름돈 값을 출력 메소드로 출력
		//거스름돈에서 1000으로 나누어 몫을 출력메소드로 출력 -1
		//거스름돈에서 1의 값 만큼 빼고 500으로 나누어 몫을 출력 메소드로 출력 -2
		//거스름돈에서 1,2의 값 만큼 빼고 100으로 나누어 값을 출력
		//스캐너 닫기
		
		
		int money, pay, rturn;
		Scanner sc = new Scanner(System.in);
		System.out.print("물건값 : ");
		money = sc.nextInt();
		System.out.print("지불금액 : ");
		pay = sc.nextInt();
		rturn = pay - money;
		System.out.println("거스름돈은 "+rturn+"원 입니다");
		
		System.out.println("1000원 : "+(rturn/1000)+"개");

		System.out.println("500원 : "+((rturn%1000) / 500)+"개");
		System.out.println("100원 : "+(((rturn%1000) % 500) / 100)+"개");
		sc.close();
	}
}
