package homework02;
// 주민등록번호로 성별 판단하기(매개변수 O 리턴값 O )
public class Method02 {
	public static void main(String[] args) {
		System.out.println(getGender("123455-2345444"));
		
	}
	
	static String getGender(String birth) {
		 char [] num = new char[birth.length()];
		  for(int i = 0; i<birth.length(); i++) {
			  num[i] = birth.charAt(i);

			  }
		  if(num[7]== '3' || num[7]=='1') {
			  return "남자";
		  } else if (num[7]=='2' || num[7]=='4') {
			  return "여자";
		  } else {
			  return "확인불가";
					  
		  }
	}
}
