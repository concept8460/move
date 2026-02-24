package gameTask;

public class Warrior extends Character {

	public Warrior() {
		super("전사", 30,10,5,15,100);
	}

	@Override
	public void normalAttack() {
		//체력 3보다 부족하면 실패, 아니면 mp 3소모
		if(this.hp < 3) {
			System.out.println("체력이 부족하여 공격 실패~~~");
		}else {
			this.mp -= 3;
			System.out.println(this.name+"가 적에게"+this.nomalDmg+"만큼에 일반피해를 입힙습니다");
		}
	}

	@Override
	public void skillAttack() {
//		피해 출력 + 체력 10 감소 + 부활 검사
		if(this.hp <= 0) {
			this.revive();
		}
		System.out.println(this.name+"가 적에게"+this.skillDmg+"만큼에 스킬피해를 입힙습니다");
		this.hp -= 10;
		if(this.hp <= 0) {
			this.revive();
		}
	}

	@Override
	public void specialAttack() {
//		전사만 사용할 수 있는 고유 행동입니다 출력
		System.out.println("전사만 사용할 수 있는 고유 행동입니다"+this.specialDmg+"만큼에 특수피해를 적에게 입힙니다");
	}
	
	
}
