package whileTest;

import java.util.Scanner;

// 7번 : 반복문 - do ~ while문
public class DowhileTest {
	public static void main(String[] args) {
		
		int i = 1;
		while (i <= 3) {
			System.out.println("i의 값: "+ i);
			i++;
		}
		
		int j = 1;
		do {
			System.out.println("j이 값 : "+ j);
			j++;
		}while(j>3);
		
		//사용자가 100보다 큰 수를 입력할 때까지 반복
		
		Scanner sc = new Scanner(System.in);
		int num = 0;
		
		do {
			System.out.println("100보다 큰 수를 입력하면 반복문을 탈출합니다.");
			System.out.print("값을 입력하시오 : ");
			num = sc.nextInt();
		}while(num <= 100);
		System.out.println("종료합니다.");
	}
}