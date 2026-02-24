package review;
// 0번 : 복습 문제
public class Review {
	public static void main(String[] args) {
		// 1. 변수를 선언하고 출력메소드를 한번만 사용해서 출력
		//[출력결과]
		//이름은 name이고 나이는 age살입니다.
		//오늘은 today 수업입니다.
		
		String name = "홍길동";
		int age = 20;
		String today = "5일차";
		
		System.out.printf("이름은 %s이고 나이는 %d살입니다.\n오늘은 %s 수업입니다.\n", name, age, today);
		
		// 2. 상수 선언 후 printf() 사용하여 출력
		//최고기온, 최저기온, 강수확률 상수 선언
		//[출력결과]
		//오늘 서울의 최고기온은 3도이고 최저기온은 -2도 입니다.
		//강수확률은 0%입니다.
		
		final int MAX_T = 3;
		final int MIN_T = -2;
		final String RAIN = "0%";
		
		System.out.printf("오늘 서울의 최고기온은 %d도이고 최저기온은 %d도 입니다.\n강수확률은 %s입니다.\n", MAX_T, MIN_T, RAIN);
		
		// 3. 아래 변수를 이용하여 정확한 평균값(실수)를 구하기
		int sum  = 7, count = 2;
		//[출력결과]
		//7 / 2 = 값
		
		System.out.println(sum + " / " + count + " = " + (double) sum/count);
		
		// 4. 아래 출력결과가 나오도록 코드 작성하기
		int num1 = 10, num2 = 3;
		//[출력결과]
		//3.0
	    //3.3333333333333335
		
		System.out.printf("%.1f\n", (double)(num1/num2));
		System.out.printf("%.16f", (double) num1/ num2);
		System.out.println();
		
	}
}
