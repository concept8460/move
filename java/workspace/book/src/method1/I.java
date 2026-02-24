package method1;
//9. 정수 배열을 매개변수로 받아 배열의 길이를 반환하는 메소드 작성하기
public class I {
		public static void main(String[] args) {
		int []arr =  new int[4];
		System.out.println(returnlength(arr));
		}
		
		
		static int returnlength(int [] arr) {
			return arr.length; 
		}
}
