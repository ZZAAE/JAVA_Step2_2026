package Chapter08;

import java.util.Scanner;


public class CharacterMain {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("기본 공격력 입력 > ");
		int power = scan.nextInt();
		
		Character[] chr = {new Warrior(), new Mage()};
		
		System.out.println("< 공격력 >");
		
		for(Character a: chr) {
			System.out.println(a.getClass().getSimpleName()+": "+a.attack(power));
		}

	}

}
