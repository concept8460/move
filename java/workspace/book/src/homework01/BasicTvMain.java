package homework01;

import java.util.Scanner;

public class BasicTvMain {
	public static void main(String[] args) {
		
		BasicTv  TV = new BasicTv("black", 20, 39800);
	
		Scanner sc = new Scanner(System.in);
	
	    boolean A = true;
	    
	    while(A) {
	    	
	    	System.out.println("tv 메뉴");
			System.out.println("1.전원 on/off");
		    System.out.println("2.채널 올리기");
		    System.out.println("3.채널 내리기");
		    System.out.println("0.종료");
		    
		    System.out.println("메뉴를 선택해주세요");
		    int choice = sc.nextInt();
		    
	    	
	        switch (choice) {
		    case 0:
		    		A= !A;
		    		break;
		    case 1:
		    		TV.poweronoff();
		    		break;
		    case 2:
		    		TV.channelUp();
		    		break;
		    case 3:
		    		TV.channelDown();
		    		break;
		    }
	        
	    }
	    

	}

	
	
	
	
}
