package twoFor;
//2번 : 이중for문
public class TwoforTest02 {
	public static void main(String[] args) {
		// * * *
		// * * *
		// * * *
		for(int i = 0; i<3; i++) {
			for(int j = 0; j<3;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println();
		
		//*
		//* *
		//* * *
		//* * * *
		for(int i = 0; i<4; i++) {
			for(int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		//1 2 3
		//1 2 3
		//1 2 3
		for(int i = 0; i< 3; i++) {
			for(int j=1; j<4; j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		 
	}
}
