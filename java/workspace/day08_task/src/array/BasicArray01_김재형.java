package array;
//day08_task 프로젝트 만들고 array 패키지 생성
//BasicArray01_본인이름.java ~BasicArray08_본인이름.java 파일 생성
public class BasicArray01_김재형 {
	public static void main(String[] args) {
		//1. 100~1까지의 값을 배열에 넣고 출력
		//로직 구성
		//int[] arr1 = new int[100] 선언(100~1까지 정수를 담을 배열, 범위가 정해져 있기 때문에 바로 선언)
		//1번째 for문으로 배열에 정수 100부터 저장(인덱스 0에 100) => [i] = 100 -i  
		//2번째 for문으로 배열의 저장된 값을 인덱스 0부터 순차적으로 출력
		
		int[] arr1 = new int[100];
		for(int i = 0; i< arr1.length; i++) {
			arr1[i] = 100-i;
		}
		for(int i = 0; i< arr1.length;i++) {
			System.out.println(arr1[i]);
		}
	}
}
