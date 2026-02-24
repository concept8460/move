package variableTest;

import java.util.Random;

//9번 : Random 클래스
public class RandomTest {
	public static void main(String[] args) {
		Random r = new Random();
		
		System.out.println(r.nextInt());
		System.out.println(r.nextInt(10)); //0~9사이의 정수 중 하나가 출력됨
		//1~10난수 출력
		System.out.println(r.nextInt(10)+1);
		//20~30 사이 난수 출력
		System.out.println(r.nextInt(11)+20);
		
		//공식 : random.nextInt(끝값-시작값 + 1) + 시작값
	}
}
