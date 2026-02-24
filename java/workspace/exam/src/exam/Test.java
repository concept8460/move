package exam;
/*
 * 문제 6. 다음과 같은 정수 배열이 있을 때, 최대값과 최소값을 출력하는 메소드를 작성하시오.

메소드 호출 방법 4가지에 맞는 메소드를 각각 정의할 것 (반환값 유무와 매개변수 유무의 조합)

- 메소드명은 다음과 같이 작성할 것 : minMax01, minMax02, minMax03, minMax04

- main 메소드에서 객체를 생성한 후, 모든 메소드를 호출하여 결과를 확인할 것
 
 */
public class Test {
	public static void main(String[] args) {
		
		Test mi = new Test();
		mi.minMax01();
		mi.minMax02(num);
		System.out.println(mi.minMax03());
		System.out.println(mi.minMax04(num));
	}
	 void minMax01() {                              // 반환값X 매개변수 X
		 int Max = 0;
		 int Min = 0;
		 int [] arr = new int [3];
		 int temp = 0;
		 arr[0] = 0;
		 for(int i = 0; i<arr.length; i++) {
			 if(arr[i]>arr[i+1]) {
				 
				 arr[i] = arr[i+1];
			 }
		 }
		 
		 
		 
		 
	 }
	 void minMax02(num) {                       // 반환값 X  매개변수 O
		 int Max = 0;
		 int Min = 0;
		 int [] arr = {1,2,3};
		 for(int i = 0; i<arr.lenth; i++) {
			 if(arr[i]>arr[1]) {
				 
			 }
		 }
		 
		 
	 }
	 int minMax03() {                          // 반환값 O  매개변수 X 
		 
	 }
	 int minMax04(num) {                       //반환값 O 매개변수 O
		 
		 return 
	 }
	
	
}
