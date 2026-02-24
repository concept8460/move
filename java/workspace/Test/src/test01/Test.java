package test01;
// 구구단 2단 부터 9 단까지 for문과 while 문을 이용해서 작성 
public class Test {
	public static void main(String[] args) {
		for(int i = 2; i<10; i++) {
			for(int j=1; j<10; j++) {
				System.out.print(i + "X" +j +"="+ (i*j)+"\t" );
			}
			System.out.println();
		}
	}
}
