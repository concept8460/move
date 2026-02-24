package scanner;

import java.util.Scanner;

//6번 : 문자열 입력받은 후 정수형으로 형변환 연산처리 
public class ScannerTest04 {
	public static void main(String[] args) {
		
		//두 정수를 입력받고 합을 출력하기
		//next()를 사용한다
		//[출력결과]
		//정수1 입력 : 20
		//정수2 입력 : 40
		//두 정수의 합은 60입니다
		
//		로직 구성
//		입력 클래스 + import
		Scanner sc = new Scanner(System.in);
		
//		정수형(int) 변수 num1, num2 선언
		int num1, num2;
		
//		print 을 통해 입력 정수1 입력 메시지 출력
		System.out.print("정수1 입력 : ");
//		num1 에 Integer.parseInt(sc.next()) 를 통해 변수 초기화
		num1 = Integer.parseInt(sc.next());
//		print 을 통해 입력 정수2 입력 메시지 출력
		System.out.print("정수2 입력 : ");
//		num2 에 Integer.parseInt(sc.next()) 를 통해 변수 초기화
		num2 = Integer.parseInt(sc.next());
		
//		정수형 변수 sum선언과 num1+num2 값 저장(초기화)
		int sum = num1 + num2;
		
//		출력 메소드로 두 정수의 합 결과를 출력 메시지 출력 
		System.out.println("두 정수의 합은 "+sum+"입니다");
		
//		스캐너 해제
		sc.close();
		
		System.out.print("정수1 입력: ");
		int num3 = Integer.parseInt(sc.next());
		sc.nextLine(); //버퍼비우기(엔터를 소모한다)
		System.out.print("정수2 입력: ");
		int num4 = Integer.parseInt(sc.nextLine());
		System.out.println("두 정수의 합은 "+ (num3 + num4) + "입니다ㄴ");
		
	}
}
