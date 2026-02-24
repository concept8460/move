package gameTask;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean check = true;
		int num = 0;
		
		String msg = "[직업를 선택하시오]\n"
				+ "1. 마법사\n"
				+ "2. 전사\n"
				+ "3. 로그\n"
				+ "캐릭터 선택 : ";
		
		String menu = "1. 기본공격\n"
				+ "2. 스킬공격\n"
				+ "3. 특수공격\n"
				+ "4. 종료"
				+ "무엇을 선택하시겠습니까? : ";
		
		System.out.print(msg);
		num = sc.nextInt();
		if(num==1) {
			Wizard wd = new Wizard();
		}else if(num==2) {
			Warrior wr = new Warrior();
		}else {
			Rogue r = new Rogue();
		}

		while(check) {
//			while(num!=1 || num!=2||num!=3) {
//				
//				System.out.print(msg);
//				num = sc.nextInt();
//			}
			if(num==1) {
				System.out.print(menu);
				int n = sc.nextInt();
				switch(n) {
				case 1:
					wd.normalAttack();
					break;
				case 2:
					wd.skillAttack();
					break;
				case 3:
					wd.specialAttack();
					break;
				case 4:
					System.out.println("종료합니다"); 
					check = false;
					break;
				default:
					System.out.println("다시 입력하세요");
					
				}
			}else if(num==2) {
				System.out.print(menu);
				int n = sc.nextInt();
				switch(n) {
				case 1:
					wr.normalAttack();
					break;
				case 2:
					wr.skillAttack();
					break;
				case 3:
					wr.specialAttack();
					break;
				case 4:
					System.out.println("종료합니다"); 
					check = false;
					break;
				default:
					System.out.println("다시 입력하세요");
					
				}
			}else if(num==3) {
				System.out.print(menu);
				int n = sc.nextInt();
				switch(n) {
				case 1:
					r.normalAttack();
					break;
				case 2:
					r.skillAttack();
					break;
				case 3:
					r.specialAttack();
					break;
				case 4:
					System.out.println("종료합니다"); 
					check = false;
					break;
				default:
					System.out.println("다시 입력하세요");
					
				}
			}

		}
	
	}
}
