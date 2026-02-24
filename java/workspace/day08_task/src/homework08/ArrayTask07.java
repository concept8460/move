package homework08;

public class ArrayTask07 {
	public static void main(String[] args) {
		//7. aBcDeFgHiJkLmNoPqRsTuVwXyZ 배열에 담고 출력(char만 사용, 선언없이)
		//로직 구성
		//
		
		
		char[] str1 = new char[26];
		for(int i = 0; i< str1.length; i++) {
			if(i%2==0) {
				str1[i] = (char)(i +'a');
			}else {
				str1[i] = (char)(i +'A');
			}
		}
		for(int i =0;i<str1.length;i++) {
			System.out.print(str1[i]);
		}
	}
}
