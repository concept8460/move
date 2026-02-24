package constructorTask;

import java.util.Scanner;
//basicTvMain 클래스
//while문 사용하여 반복실행
//tv 메뉴
//	1. 전원 on/off
//	2. 채널 올리기
//	3. 채널 내리기
//	0. 종료
//번호를 잘못 입력시 잘못입력햇습니다 출력 후 다시 메뉴로 돌아가기
public class BasicTvMain {
	public static void main(String[] args) {
		BasicTv tv = new BasicTv("red", 100, 100);
		
		int menu;
		boolean check = true;
		Scanner sc = new Scanner(System.in); 
		
		while(check) {
			System.out.print("[tv 메뉴]\n"
					+ "1. 전원 on/off\n"
					+ "2. 채널 올리기\n"
					+ "3. 채널 내리기\n"
					+ "0. 종료\n"
					+ "번호입력 : ");
			menu = sc.nextInt();
			
			switch(menu) {
			case 1:
				tv.powerOnOff();
				break;
			case 2:
				tv.channelUp();
				break;
			case 3:
				tv.channelDown();
				break;
			case 0:
				System.out.println("tv 메뉴를 종료합니다");
				tv.powerOnOff();
				check = false;
				break;
			default:
				System.out.println("번호를 잘못 입력 했습니다");
				System.out.println("tv 메뉴 돌아갑니다");
			}
		}	
	}
}
