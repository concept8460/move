package homework08;

import java.util.Scanner;

public class ArrayTask08 {
	public static void main(String[] args) {
		//8. 5개의 정수를 입력받은 뒤 그 값을 배열에 담고 최대값과 최소값 출력
		//로직 구성
		//스캐너 클래스 + import
		//int[] num = new int[5](5개의 정수를 입력받은 뒤 저장할 배열 생성)
		//최대값과 최소값을 저장할 정수형 변수 선언
		//1번째 for문을 통해 배열에 정수 값 입력
		//2번째 for문으로 최대값 구하기
		//3번째 for문으로 최소값 구하기
		
		Scanner sc = new Scanner(System.in);
		int[] num = new int[5];
		int max, min;
		
		for(int i =0; i<num.length;i++) {			
			System.out.print((i+1)+"번째 정수 입력 : ");
			num[i] = sc.nextInt();
		}
		max = num[0];
		min = num[0];
		for(int i =0;i<num.length;i++) {
			if(max < num[i]) {
				max = num[i];
			}
		}
		for(int i =0;i<num.length;i++) {
			if(min > num[i]) {
				min = num[i];
			}
		}
		System.out.println("최대값 : "+max);
		System.out.println("최소값 : "+min);
		
	}
}
