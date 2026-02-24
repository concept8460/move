package scanner;

import java.util.Scanner;

//4번 : next()와 nextLine() 차이
public class ScannerTest02 {//클래스 중괄호 시작
	public static void main(String[] args) {//main메소드 중괄호 시작
		
		//입력클래스 + import
		Scanner sc = new Scanner(System.in);
//		sc.next();
//		sc.next();
//		sc.next();
		
//		sc.nextLine();
//		sc.nextLine();
//		sc.nextLine();
		
		System.out.println("이름 입력 : ");
		String name1 = sc.next();
		System.out.println(name1);
		String name2 = sc.nextLine();
		System.out.println(name2);
		
		
	}//main 메소드 중괄호 끝
}//클래스 중괄호 끝
