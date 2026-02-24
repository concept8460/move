package gameTask;

public class Wizard extends Character {

	public Wizard() {
		super("마법사", 15,30,1,30,0);
	}

	@Override
	public void normalAttack() {
		this.hp -= 2;
		if(this.hp<=0) {
			this.revive();
		}
		System.out.println("마법사가 적에게"+this.nomalDmg+"만큼에 데미지를 입힙습니다");
	}

	@Override
	public void skillAttack() {
		//mp가 부족하면 출력 후 스킬 사용 실패
		if(this.checkMp(this.mp)) {
			System.out.println("마법사가 적에게"+this.skillDmg+"만큼에 데미지를 입힙습니다");
		}else {
			System.out.println("mp가 부족합니다");
		}
		
	}

	@Override
	public void specialAttack() {
		// 마법사는 특수공격이 없습니다 출력
		System.out.println("마법사는 특수공격이 없습니다");
	}
	
	

}
