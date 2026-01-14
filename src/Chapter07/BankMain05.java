package Chapter07;

import java.util.Scanner;

public class BankMain05 {

	public static void main(String[] args) {
		//일산점 031-123-5678 이자율 5.3f
		//종로점 02-852-9856
		
		Scanner scan = new Scanner(System.in);
		System.out.println("지점명 입력 > ");
		String point = scan.next();
		System.out.println("전화번호 입력 > ");
		String tel = scan.next();
		
		Bank bank1 = new Bank(point, tel);
		
		
		System.out.println(point+" 지점의 퇴직연급 이자를 입력 > ");
		float inter = scan.nextFloat();
		Bank.interest = inter;
		bank1.getBank();
		System.out.println();

		System.out.println("지점명 입력 > ");
		String point2 = scan.next();
		System.out.println("전화번호 입력 > ");
		String tel2 = scan.next();
		
		Bank bank2 = new Bank(point, tel);
		
		bank2.getBank();
		System.out.println();
	}

}
