package print;

public class PrintTask02 {
	public static void main(String[] args) {
//      문제1. 아래 값을 이용하여 자리수를 맞춰 출력하기(10자리기준, printf()만 사용)
//      상품명      가격
//      노트북      1200000
//      마우스      55000
		int noteBook = 1200000;
		int mouse = 55000;
      
//      상품명    가격
//      노트북  1200000
//      마우스    25000
		
		System.out.printf("%s%10s\n노트북%10d\n마우스%10d", "상품명", "가격", noteBook, mouse);
		System.out.println();
      
//      문제2. 아래 조건을 만족하는 프로그램 작성하기
//      변수 : 이름(String), 나이(int), 키(double, 170.32)
//      상수   : 최대나이 = 100
//      출력 printf()사용, 키는 소수점 첫째자리까지 사용
		
		String name = "김재형";
		int age = 25;
		final int MAX_AGE = 100;
		double height = 170.32;
		
		System.out.printf("이름은 %s이고 나이는 %d, 키는 %.1f 이다. 최대나이는 %d", name, age, height, MAX_AGE);
      
//      문제3. 에러가 발생하는 이유를 주석으로 작성하기
//      final int MAX = 10;
//      MAX = 20;
		//★ final 로 선언된 상수는 한 번만 값을 할당이 가능하다
		// 이미 10으로 초기화된 MAX 에 다시 값을 대입하려 해서 에러발생
      
//      문제4. 다음 조건에 맞는 상수를 선언하고 출력하기(상수명 규칙 반드시 지킬것)
//      최대 인원수 : 30
//      원주율 : 3.1415
//      학교이름 : 코리아학교
		
		final int MAX_PEOPLE = 30;
		final double PI = 3.1415;
		final String SCHOOL_NAME = "코리아학교";
		
		System.out.println();
		System.out.printf("최대 인원수 : %d\n원주율 : %.4f\n학교이름 : %s", MAX_PEOPLE, PI, SCHOOL_NAME);
	}
}
