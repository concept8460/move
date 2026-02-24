package array;

import java.util.Scanner;

public class BasicArray03_김재형 {
	public static void main(String[] args) {
		//3. 3명의 수학점수를 사용자에게 입력받아 배열에 저장하고 평균 점수를 출력
		//로직 구성
		//입력클래스 + import 
		//int[] math = new int[3]; 선언(3명의 수학 점수를 배열에 저장)
		//int sum = 0; 선언 (3명의 수학점수의 합을 저장할 변수)
		//1번째 for문으로 배열 math에 순차적으로 3명의 수학 점수 입력하고 저장
		//2번째 for문으로 배열 math에 저장된 3명의 수학점수를 순차적으로 불러와 sum에 누적해서 저장
		//sum/3 으로 평균을 출력(printf의 %.2f를 사용해서(double)sum/3 을 소수점 2자리까지 출력)
		
		Scanner sc = new Scanner(System.in);
		int[] math = new int[3];
		int sum = 0;
		
		for(int i = 0; i < math.length; i++) {
			System.out.print(i+"번째 수학점수 입력 : ");
			math[i] = sc.nextInt();
		}
		
		for(int i = 0; i< math.length;i++) {
			sum += math[i];
		}
		System.out.printf("%.2f", (double)sum/3);
	}
}
