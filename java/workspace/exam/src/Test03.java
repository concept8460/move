//9. 정수 배열을 매개변수로 받아 배열의 길이를 반환하는 메소드 작성하기
public class Test03 {
	public static void main(String[] args) {
		
		Test03 mt = new Test03();
		int [] arr = new int[4] ;
		 arr = new int[] {1,2,4,5};
		System.out.println(mt.print(arr));
		
	}
	
	
	 int  print(int[]b) {
		return b.length;
	 }
	
}
