package array;

public class BasicArray07_김재형 {
	public static void main(String[] args) {
		//7. aBcDeFgHiJkLmNoPqRsTuVwXyZ 배열에 담고 출력(char만 사용, 선언없이)
		//로직 구성
		//char만을 이용하여 작성해야 하기 때문에 char 배열선언(크기는 문장의 길이인 26으로)
		//해당 문장은 홀수 번째 단어는 소문자, 짝수 번째 단어는 대문자로 구성됨
		//for문을 사용해 char배열에 문자를 순차적으로 저장
		//		if문을 통해 홀수 번째와 짝수 번째에 따라 저장되는 문자를 구분 (인덱스%2를 통해 홀,짝 구분)
		//배열에 저장된 값을 for문을 통해 출력(print로 한줄로 출력) 
		
		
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
