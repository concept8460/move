package method;
//9번 : Call by Reference
public class CallbyReference {
	public static void main(String[] args) {
		//java의 기본 참조 타입 복사는 얕은 복사이다
		
		//참조값과 call by value
		int[] ar = {1,2,3};  //  배열 선언 및 초기화 
		System.out.println(ar); //참조값(heap메모리)	[I@28a418fc
//		System.out.println("메소드 호출 전 : "+ar[0]);//1
		
//		modifyArray(ar); //메소드 호출
//		System.out.println("메소드 호출 전 : "+ar[0]);//1
		//main의 ar주소값이 얕은 복사로 복사되어 전달됨(modifyArray메소드)
		//복사된 주소값이 같은 배열을 가리킴
		//배열 내부의 값 변경 -> 외부 배열도 변경됨
		//배열 요소에 영향을 끼친다(원본에 영향있음)
		
		System.out.println(ar); // 배열 변수 ar 출력 값 = 시작주소값 
		System.out.println("array2 메소드 호출 전 : "+ar[0]);//1
		modifyArray2(ar); //  modifyArray2 메소드 매개변수 ar   메소드 호출  [I@681a9515
		System.out.println("array2 메소드 호출 후 : "+ar[0]);// 1
		//stack 영역에 modifyArray2 메소드가 빠지면서  배열변수  ar인덱스 0번째 값 출력 
		System.out.println(ar); //  ar 참조변수 시작주소값 [I@28a418fc
	}
	
	static void modifyArray(int[] ar) {           // static 이기 때문에 객체를 생성하지 않아도 사용가능        
		System.out.println(ar);//[I@28a418fc
		ar[0] = 10;
		//main의 ar주소값이 얕은 복사로 복사되어 전달됨(modifyArray메소드)
		//복사된 주소값이 같은 배열을 가리킴
		//배열 내부의 값 변경 -> 외부 배열도 변경됨
		//배열 요소에 영향을 끼친다(원본에 영향있음)
		//객체 내부 값 변경 -> 원본 반영
	}
	
	static void modifyArray2(int[] ar) {           // 객체 필요 없음 
		ar = new int[] {10,20,30}; //참조 재할당 -> 원본 미반영
		System.out.println(ar); //[I@681a9515
		//처음엔 같은 주소를 받음
		//메소드 내부에서 ar = new int[] {...} 새로운 배열 주소로 변경
		//이 변경은 메소드 내부에서만 유효
		
	}
}
