package forTest;

public class ForTaskt00 {
	public static void main(String[] args) {
//      정수 num이 있을 때 아래 규칙을 적용하여
//      최종 합(sum)을 출력하기
//
//      - for문 1번만 사용
//      - 숫자 처리 규칙(순서 있음)
//         7의 배수이면 아무 처리도 하지 않고 다음 반복으로 넘어간다(기타제어문 사용필요)
//         i가 짝수면 i * 3을 합에 더한다
//         i가 홀수면 i를 합에 더한다
//         합이 150 이상 되는 순간 현재 값을 더한 뒤 반복을 즉시 종료한다(기타제어문 사용필요)
//      
//         num은 50으로

		int num = 0;
		for (int i = 1; true; i++) {
			if (i % 7 == 0) {
				System.out.println(i + "은 7의 배수입니다");
				continue;
			} else if (i % 2 == 0) {
				num += i * 3;
				System.out.println(i + "은 짝수입니다 현재 합은 " + num);
				if (num >= 150) {
					System.out.println("sum : " + num);
					break;
				}
			} else {
				num += i;
				System.out.println(i + "은 홀수입니다 현재 합은 " + num);
				if (num >= 150) {
					System.out.println("sum : " + num);
					break;
				}
			}
		}
	}
}
