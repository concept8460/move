package oper;
//8번 : 산술 연산자(+-*/%)
public class OperTest01 {
	public static void main(String[] args) {
		
		int num1 = 10, num2 = 20;
		double num3 = 5.5, num4 = 2.5;
		String str1 = "hello", str2 = " java";
		
		System.out.println("=====덧셈=====");
		System.out.printf("%d + %d = %d\n", num1, num2, num1+num2);
		System.out.println(num3+" + "+ num4 + " = "+ (num3+num4));
		System.out.printf("%.1f + %.1f = %.1f\n", num3, num4, num3+num4);
		System.out.println(num1+" + "+ num3 + " = "+ (num1+num3));
		System.out.println(str1+str2);
		
		System.out.println("=====뺄셈=====");
		System.out.println(num1+" - "+ num2 + " = "+ (num1-num2));
		System.out.println(num3+" - "+ num4 + " = "+ (num3-num4));
		System.out.println(num1+" - "+ num4 + " = "+ (num1-num4));
		
		System.out.println("=====곱셈=====");
		System.out.println(num1+" * "+ num2 + " = "+ (num1*num2));
		System.out.println(num3+" * "+ num4 + " = "+ (num3*num4));
		System.out.println(num1+" * "+ num4 + " = "+ (num1*num4));
		
		System.out.println("=====나눗셈=====");
		System.out.println(num1+" / "+ num2 + " = "+ (num1/num2));
		System.out.println(num3+" / "+ num4 + " = "+ (num3/num4));
		System.out.println(num1+" / "+ num4 + " = "+ (num1/num4));
		
		System.out.println("=====나머지=====");
		System.out.println(num1+" % "+ num2 + " = "+ (num1%num2));
		System.out.println(num3+" % "+ num4 + " = "+ (num3%num4));
		System.out.println(num1+" % "+ num4 + " = "+ (num1%num4));
		
		//복합대입연산자
		int num = 10;
		System.out.println("num의 현재 값 : "+ num);
//		num = num + 2;
		num += 2;
		System.out.println("num의 현재 값 : "+ num);
		num += num;
		System.out.println("num의 현재 값 : "+ num);
		num -= 2.5;
		System.out.println("num의 현재 값 : "+ num); //실제 계산값은 21.5인데 21로 나온이유 : int 형 변수에 저장했기 때문
		
		//int num = 10;
		//num += 11.5;
		//System.out.println(num);
		//21.5가 아닌 21인 이유
		
		//num = num + 11.5; //일반 대입연산자면 컴파일 에러
		//강제형변환 필요
		
		//복합대입연산자는 컴파일러가 내부적으로 아래와 같이 처리한다
		//num = (int)(num+11.5);
		//복합대입연산자는 강제형변환을 자동으로 수행
		
	}                                                     
}
