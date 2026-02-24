package oper;

import java.util.Scanner;

public class OperTask02 {
	public static void main(String[] args) {
		// 1. 이름과 나이, 취미를 순서대로 입력받기
//      (입력메소드 이름과 취미 nextLine()사용, 나이는 next()사용)
//      출력 시 printf 사용, 형변환 반드시 적용해서 출력할 것, 덧셈연산자 사용

      // 이름입력 : 홍길동
      // 나이입력 : 20
      // 취미입력 : 여행
      // [출력]
      // 홍길동은 20살이고 취미는 여행입니다.
      // 홍길동은 2026년에 21살입니다.
		
		//로직구성
		//스캐너 클래스 + import
		//이름, 나이, 취미 값을 저장할 변수 선언 
		//이름을 입력받는 메시지 출력
		//name에 입력받은 값을 저장
		//나이를 입력받는 메시지 출력
		//age에 입력받은 값을 저장
		//취미를 입력받는 메시지 출력
		//like에 입력받은 값을 저장
		//입력받은 값을 printf()으로 출력
		
		String name, like, age;
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("이름입력 : ");
		name = sc.nextLine();
		System.out.printf("나이입력 : ");
		age = sc.next();
		sc.nextLine();
		System.out.print("취미입력 : ");
		like = sc.nextLine();
		
		System.out.printf("%s은 %s살이고 취미는 %s입니다.\n%s은 2026년에 %s살입니다.", name, age, like, name, Integer.parseInt(age) + 1);

      // 2. 코인노래방 프로그램
      // 사용자에게 금액을 입력받고 부를 수 있는 곡 수, 잔 돈을 출력
      // 금액입력 :
      // 노래 1곡당 가격 : 600원
      // [출력]
      // 0곡을 부를 수 있으며 잔돈은 00원 입니다
		
		//스캐너 클래스 + import
		//금액을 입력받을 변수 선언(int)
		//노래 1곡당 가격 600원을 상수로 선언
		//금액입력 메시지 출력
		//금액에 입력받은 값을 저장
		//금액 / 600 => 부를 수 있는 곡 수, 금액 % 600 => 잔돈으로 출력

	}
}
