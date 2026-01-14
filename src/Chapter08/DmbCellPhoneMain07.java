package Chapter08;

public class DmbCellPhoneMain07 {

	public static void main(String[] args) {
		DmbCellPhone dmb = new DmbCellPhone("JAVA폰", "black", 11);
		
		//상속받은 필드
		System.out.println("모델: "+dmb.model);
		System.out.println("색상: "+dmb.color);
		
		System.out.println();
		
		//자식클래스 필드
		System.out.println("채널: "+dmb.channel);
		
		System.out.println();
		
		//전화통화 구현
		dmb.powerOn();
		dmb.bell();
		dmb.sendVoice("여보세요.");
		dmb.receiveVoice("네 안녕하세요.");
		dmb.sendVoice("좀 이따 봅시다.");
		dmb.hangUp();
		dmb.powerOff();

	}

}
