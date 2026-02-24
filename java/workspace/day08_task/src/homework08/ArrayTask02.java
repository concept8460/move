package homework08;

public class ArrayTask02 {
	public static void main(String[] args) {
		//2. 1~10까지의 값을 배열에 넣고 총 합을 출력
		//로직 구성
		//int[] arr2 = new int[10] 선언
		//int sum = 0; 선언(1~10까지 숫자의 합을 저장할 변수)
		//1번째 for문으로 arr2[0]부터 1~10까지 정수 저장([i] = i + 1)
		//2번째 for문으로 arr2[0]부터 배열에 저장된 값을 sum에 누적해서 저장
		//sum 값 출력
		
		int[] arr2 = new int[10];
		int sum  = 0;
		for(int i = 0;i<arr2.length;i++) {
			arr2[i] = i + 1;
		}
		for(int i = 0; i< arr2.length; i++) {
			sum += arr2[i];
		}
		System.out.println(sum);
		
	}
}
