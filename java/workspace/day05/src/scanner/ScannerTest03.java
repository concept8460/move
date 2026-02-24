package scanner;

import java.util.Scanner;

//5번 : 입력 메소드 활용
public class ScannerTest03 {
	public static void main(String[] args) {
		//이름을 입력해주세요 : 
		//000님 안녕하세요
		//000님 안녕히가세요
		
		//로직구성
		//1) 입력 클래스 import
		//2) 입력 메시지 출력메소드(print)
		//3) 문자열 변수 = 입력메소드 next(), nextLine()
		//4) 출력
		//5) sc.close() 입력클래스 해제
		
		System.out.print("이름을 입력해주세요 : "); 	//입력을 위한 메시지 출력
		Scanner sc = new Scanner(System.in);	//입력 클래스 + import 
		String name = sc.nextLine();			//문자열 변수 name 선언과 입력 메소드를 통해 입력 받은 문자열 저장(초기화)
		System.out.println(name+"님 안녕하세요");	//문자열 변수에 저장된 문자열을 포함한 메시지 출력1
		System.out.println(name+"님 안녕히가세요");	//문자열 변수에 저장된 문자열을 포함한 메시지 출력2
		sc.close();								//입력 클래스 해제
	}
}
