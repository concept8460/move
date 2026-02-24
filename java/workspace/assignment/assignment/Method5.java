package assignment;
//5. 정수 배열을 매개변수로 받아 배열의 모든 요소를 출력하는 메소드 작성하기

public class Method5 {
  public static void main(String[] args) {
	
	  Method5 mt5 = new Method5();
	  
	  int[]arr =  new int[5];
	   arr = new int[]{1,2,3,4,5};
	  mt5.print(arr);
	  
}
  
  void print(int[]arr) {
	  
	  for(int i = 0 ; i<arr.length; i++) {      // 하거나 for each 문으로 간단하게 사용가능 
		  System.out.println(arr[i]); // for(int num : arr) {    출력메소드에 arr }
	  }
  }
  
  
  
  
  
  
}
