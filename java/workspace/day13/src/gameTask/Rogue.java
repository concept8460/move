package gameTask;

public class Rogue extends Character{

	public Rogue() {
		super("로그", 20,20,3,20,0);
	}

	@Override
	public void normalAttack() {
		//mp3 소모, 부족하면 실패
		if(this.checkMp(this.mp)) {
			this.mp -= 3;
			System.out.println(this.name+"가 적에게"+this.nomalDmg+"만큼에 일반피해를 입힙습니다");
		}else {
			System.out.println("mp가 부족하여 공격 실패~~~");
		}
		
	}

	@Override
	public void skillAttack() {
		//mp2 소모 + hp 5소모, 부족하면 실패
		if(this.mp > 2 && this.hp > 5) {
			this.mp -= 2;
			this.hp -= 5;
			System.out.println(this.name+"가 적에게 "+this.skillDmg+"만큼에 스킬피해를 입힙습니다");
		}else {
			System.out.println("공격 실패~~~~");
		}
		
	}

	@Override
	public void specialAttack() {
		//20~100사이의 무작위 피해량 출력(Random클래스 사용)
		this.specialDmg = (int)(Math.random()*100) + 20;
		System.out.println(this.name+"가 적에게 "+this.specialDmg+"만큼에 무작위 특수피해를 입힙습니다");
		
	}
	
	

}
