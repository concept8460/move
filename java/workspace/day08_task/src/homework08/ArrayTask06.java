package homework08;

public class ArrayTask06 {
	public static void main(String[] args) {
		//6. A ~ F까지 중 C만 제외하고 배열에 담아 출력
		//로직 구성
		//int[] ch2 = new int[5]; (char 형태인 'A'~'F'을 아스키코드로 자동형변환 되기 때문에 int 배열에 담을 수 있다)
		//1번째 for문으로 배열 ch에 A~F까지 문자를 저장한다
		//		if문으로 사용해 'C'가 입력될려고 하면 제어문 continue를 통해 건너뛰기
		//2번째 for문으로 배열 ch에 저장된 문자를 출력한다(강제형변환 이용해 정상적으로 출력된다)
		
		int[] ch = new int[6];
		for(int i = 0; i < ch.length; i++) {
			if(i + 'A' == 'C') {
				continue;
			}
			ch[i] = 'A' + i;
		}
		for(int i = 0; i<ch.length; i++) {
			System.out.println((char)ch[i]);
		}
	}
}
