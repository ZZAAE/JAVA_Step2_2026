package Chapter09;

public class Wizard extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("🪄🪄🪄 마법 공격! <<궁극기 사용>>");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("❤️‍🩹❤️‍🩹❤️‍🩹 회복 물약 사용 <<hp 전체 회복>>");
		
	}

}
