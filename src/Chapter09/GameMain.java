package Chapter09;

public class GameMain {

	public static void main(String[] args) {
		System.out.println("====전사 전투====");
		play(new Warrior());
		System.out.println();
		System.out.println("====마법사 전투====");
		play(new Wizard());
		System.out.println();

	}
	
	public static void play(GameCharacter a) {
		a.fight();
	}

}
