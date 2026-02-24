package homework08;

public class ArrayTask05 {
	public static void main(String[] args) {
		//5. A ~ F까지를 배열에 값을 넣고 출력
		//로직 구성
		//int[] ch1 = new int[6]; (char 형태인 'A'~'F'을 아스키코드로 자동형변환 되기 때문에 int 배열에 담을 수 있다)
		//1번째 for문으로 배열 ch1에 A~F까지 문자를 저장한다
		//2번째 for문으로 배열 ch1에 저장된 문자를 출력한다(강제형변환 이용해 정상적으로 출력된다)
		
		int[] ch1 = new int[6];
		for(int i = 0; i < ch1.length; i++) {
			ch1[i] = 'A' + i;
		}
		for(int i = 0; i<ch1.length; i++) {
			System.out.println((char)ch1[i]);
		}
	}
}
