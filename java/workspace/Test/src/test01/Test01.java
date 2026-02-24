package test01;

public class Test01 {
	public static void main(String[] args) {
		int i = 2;
		int j = 1;
		
 		while(i<10) {
 			j=1;
 			while(j<10) {
				System.out.print(i + "X" + j + "=" + (i*j) + "\t");
				j++;				
			}
 			
 			System.out.println();
			i++;
		}
	}
}
