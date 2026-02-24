package task;

public class ProductTest {
	//상품관리 프로그램  
    //ProductTest 실행클래스
    //   Product 클래스의 객체 3개 생성
    //  Product 배열 사용
    //   가격이 10000원 이상의 상품 출력
	public static void main(String[] args) {
		Product pt1 = new Product("노트북", 2000000);
		Product pt2 = new Product("커피", 2500);
		Product pt3 = new Product("신발", 70000);
		
		Product[] arr = {pt1, pt2, pt3};
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i].price >= 10000) {
				arr[i].printInfo();
			}
		}
		
	}
}
