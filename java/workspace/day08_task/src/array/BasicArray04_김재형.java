package array;

public class BasicArray04_김재형 {
	public static void main(String[] args) {
		//4. 0 1 2 3 0 1 2 3 배열에 담고 출력
		//로직 구성
		//int[] arr3 = new int[8]; 선언(정수를 담을 배열 선언)
		//0 1 2 3  |  0 1 2 3 로 저장할 수 들의 규칙을 이용하여 for문을 이용해 배열에 저장
		//for문을 이용해 arr3에 저장된 값을 출력
		
		int[] arr3 = new int[8];
		
		for(int i = 0; i<4;i++) {
			arr3[i] = i;
		}
		for(int i = 4; i<arr3.length;i++) {
			arr3[i] = i - 4;
		}
		for(int i = 0; i<arr3.length;i++) {
			System.out.print(arr3[i]+" ");
		}
		System.out.println();
	}
}
