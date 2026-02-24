package constructorTask;

//필드 : 색상(String color), 크기(int size), 가격(int price), 전원상태(boolean power), 채널(int ch)
//생성자 : 색상, 사이즈, 가격을 초기화
//		색상, 크기, 가격, 전원상태(꺼짐) 초기화
//		색상, 크기, 전원상태(켜짐), 채널 초기화

//메소드 : powerOnOff() tv전원을 켜거나 끈다 => TV전원이 켜졌습니다 or TV전원이 꺼졌습니다 출력
//		channelUp()		채널을 1증가 출력 => TV 전원이 켜졌을 때만 증가 가능
//									=> 채널의 최소번호 1, 최대번호 500
//		channelDown()	채널을 1감소 출력
//		isPowerOn()		tv전원이 켜져있는지 반환


//basicTvMain 클래스
//	while문 사용하여 반복실행
//	tv 메뉴
//		1. 전원 on/off
//		2. 채널 올리기
//		3. 채널 내리기
//		0. 종료
//번호를 잘못 입력시 잘못입력햇습니다 출력 후 다시 메뉴로 돌아가기

//배열, 컬렉션 사용금지
//static 붙이기 금지

public class BasicTv {
	//필드
	String color;
	int size;
	int price;
	boolean power;
	int ch = 1;
	
	//생성자
	public BasicTv(String color, int size, int price) {
		this.color = color;
		this.size = size;
		this.price = price;
	}
//	색상, 크기, 가격, 전원상태(꺼짐)
	public BasicTv(String color, int size, int price, boolean power) {
		this.color = color;
		this.size = size;
		this.price = price;
		this.power = power;
	}
//	색상, 크기, 전원상태(켜짐), 채널 초기화
	public BasicTv(String color, int size, boolean power, int ch) {
		this.color = color;
		this.size = size;
		this.power = power;
		this.ch = ch;
	}
	
	
	//메소드
	void powerOnOff() {
//		tv전원을 켜거나 끈다
		if(!isPowerOn()) {
			power = true;
			System.out.println("tv전원이 켜졌습니다");
		}else {
			power = false;
			System.out.println("tv전원이 꺼졌습니다");			
		}
	}
	
	void channelUp() {
//		채널을 1증가 출력
		if(isPowerOn()) {
			if(ch < 500) {
				ch++;
				System.out.println("현재 채널 번호 : " + ch);
			}else {
				System.out.println(ch+"번은 최대번호 입니다");
				ch=500;
			}
		}else {
			System.out.println("tv전원이 꺼져있는 상태입니다");
		}
	}
	
	void channelDown() {
//		채널을 1감소 출력
		if(isPowerOn()) {
			if(ch > 1) {
				ch--;
				System.out.println("현재 채널 번호 : " + ch);
			}else if(ch <= 1){
				ch=1;
				System.out.println(ch+"번은 최소번호 입니다");
			}
		}else {
			System.out.println("tv전원이 꺼져있는 상태입니다");
		}
	}
	
	boolean isPowerOn() {
//		tv전원이 켜져있는지 반환
		if(power) {
			return true;
		}else {
			return false;			
		}
	}
}
