package controlStatement;

public class Task03 {
   public static void main(String[] args) {
      //1. 1부터 100까지 반복하면서 숫자 출력
      //조건 
      //1) 5의 배수는 출력하지 않는다
      //2) 7의 배수는 출력하지 않는다
      //3) 숫자 사이를 tab으로 구분한다
      //4) 출력된 숫자의 개수가 20개가 되면 즉시 종료(숫자 기준 x 출력 개수 기준!!!)
	   
	  int count = 0;
	   for(int i = 1; i <= 100; i++) {
		  if(i%5==0) {
			  continue;
		  }else if(i%7==0) {
			  continue;
		  }else {
			  System.out.print(i+"\t");
			  count++;
			  if(count == 20) {
				  break;
			  }
		  }
	  }
	   System.out.println();
      
      //2. 1부터 시작해서 숫자를 계속 더한다
      //조건
      //1) 짝수만 더한다
      //2) 누적합이 500을 초과하는 순간
      //      그 숫자까지는 포함 후 즉시종료(더한 직후 합이 초과)
      //3) 최종 합과 종료된 숫자 출력
      //4) while문 사용
	   
	   int sum = 0;
	   for(int i = 1; true; i++) {
		   if(i%2==0) {
			   sum += i;
			   if(sum > 500) {
				   System.out.println(sum);
				   break;
			   }
		   }
	   }
      
      //3. 알파벳 대문자 A부터 Z까지 출력
      //조건
      //1) 모음(A, E, I, O, U)은 출력하지 않는다
      //2) 출력은 한줄에 모두 출력(띄어쓰기도 하지말것-다붙여서 출력)
      //3) 출력된 문자가 10개가 되면 즉시 종료(출력된 문자 개수가 10개!!!!)
	   
	   int cnt = 0;
	   for(int i = 65; i <= 90;i++) {
		   if(i == 65 || i == 69 || i == 73 || i == 79 || i == 85) {
			   continue;
		   }else {
			   System.out.printf("%c", i);
			   cnt++;
			   if(cnt == 10) {
				   break;
			   }
		   }
	   }
	   System.out.println();
	   
      
      //4. 정수형 변수 num = 1이 있을 때 아래 조건을 만족하는 while문 작성
      //(어려운 문제 중첩 while문 필요)
      //조건
      //0) for문 사용 금지
      //1) num을 계속 증가시킨다
      //2) 각 num의 자릿수 합을 구한다(ex : 37 -> 3 + 7 = 10)
      //3) 자릿수의 합이 10의 배수이면 출력
      //4) 출력된 횟수가 5번이 되면 종료
	   
//	   int num = 1;
//		  count = 0;
//		  int first = 0, second = 0;
//		  
//		  while(count < 5) {
//			  num++;
//			  
//			  first = num/10;
//			  second = num%10;
//			  
//			  if((first+second)%10==0) {
//				  System.out.println(num);
//				  count++;
//			  }
//			  
//		  }
	   
	   int num4 = 1;//초기값
	   int count2 = 0;//출력횟수
	   
	   while(true) {
		   int sumNum = 0;//자릿수의 합
		   int temp = num4;//임시저장
		   
		   while(temp > 0) {
			   sumNum = sumNum + temp % 10;
			   temp /= 10;
		   }
		   
		   if(sumNum % 10 == 0) {
			   System.out.println(count2+1+"번째 "+num4+"의 자릿수의 합 "+sumNum);
			   count2++;
		   }
		   num4++;
		   if(count2 == 30) {
			   break;
		   }
	   }
   }
}
