package homework01;

public class BasicTv {
	
  private String color;
  private int size;
  private int price;
  private boolean power;
  private int ch = 1;
  
  public BasicTv(String color, int size, int price) {
	
	this.color = color;
	this.size = size;
	this.price = price;
	
  }

  public BasicTv(String color, int size, int price, boolean power) {
	
	this.color = color;
	this.size = size;
	this.price = price;
	this.power = power;
  }

  public BasicTv(String color, int size, boolean power, int ch) {
	this.color = color;
	this.size = size;
	this.power = power;
	this.ch = ch;
  }
  
  
   void poweronoff() {
	   
	   power = !power;
	   System.out.println(power);
	   
   }
  
   void channelUp() {
	  if(power==true) {
	  if(ch>=500) {
		     ch = 1; 
	  }else {
		  ch++;
	  }
	  
	  } else  {
		  System.out.println("전원을 켜주세요");
	  }
	  System.out.println("현재 채널은"+ ch+"번 입니다");
	  
	  
	  
	   
   }
  
//   void channelDown() {
//	  if(power==true) {
//		  if(ch==1) {
//			  
//			  ch = 500;
//			  
//		  }else {
//			  ch--;
//		  }  	  		  
//	  }else {
//		  System.out.println("전원을 켜주세욧");
//	  }
//	  
//   }
//  
 void channelDown() {
	  if(ispoweron()) {
		  if(ch==1) {
			  
			  ch = 500;
			  
		  }else {
			  ch--;
		  }  	  		  
	  }else {
		  System.out.println("전원을 켜주세욧");
	  }
	     System.out.println("현재 채널 번호 :" + ch);
 }

   
   	boolean ispoweron() {
   		  if(power==true) {
//   			  System.out.println("전원이 켜져 있습니다");
   			      return  true; 
   		  } else {
//   			  System.out.println("전원이 꺼져 있습니다");
   			  	  return  false;
   		  }
   	}
  
}
