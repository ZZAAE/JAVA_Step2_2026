package Chapter08;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("기본 공격력 입력 > ");
		int power = scan.nextInt();
		
		System.out.println("전사의 스킬: "+useSkill(new Warrior(), power));
		System.out.println("마법사의 스킬: "+useSkill(new Mage(), power));

	}
	
	public static int useSkill(Character a, int power) {
		return a.attack(power);
	}

}
