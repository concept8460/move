package homework02;

public class Method01 {
	public static void main(String[] args) {
		
		System.out.println(countWord("i love java"));
		
	}
	
	
	static int  countWord(String str) {
		char[] arr = new char[str.length()];
		int count = 0;
		for(int i=0; i<str.length(); i++) {
			arr[i]= str.charAt(i);
			if(arr[i]==32) {
				count++;
			}
		} return count+1;
		
		
	}
}

