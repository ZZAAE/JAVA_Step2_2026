package Chapter08;

import java.util.Scanner;

public class ExampleMain11 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		/*
		 * System.out.println("첫번째 숫자 > "); int n1 = scan.nextInt();
		 * System.out.println("두번째 숫자 > "); int n2 = scan.nextInt();
		 * 
		 * CalPlus p = new CalPlus(); System.out.print("CalPlus : ");
		 * System.out.println(p.getResult(n1, n2));
		 * 
		 * System.out.println("첫번째 숫자 > "); n1 = scan.nextInt();
		 * System.out.println("두번째 숫자 > "); n2 = scan.nextInt();
		 * 
		 * System.out.print("CalMinus : "); CalMinus m = new CalMinus();
		 * System.out.println(m.getResult(n1, n2));
		 */
		
		// 방법1
		/*
		 * Example[] calculators = { new CalPlus(), new CalMinus() }; for(int
		 * i=0;i<calculators.length;i++) {
		 * 
		 * System.out.println("첫번째 숫자 > "); int n11 = scan.nextInt();
		 * System.out.println("두번째 숫자 > "); int n22 = scan.nextInt();
		 * System.out.println("계산 결과: "+calculators[i].getResult(n11, n22)); }
		 */
		
		System.out.println("첫번째 숫자 > "); 
		int a = scan.nextInt();
		System.out.println("두번째 숫자 > "); 
		int b = scan.nextInt();
		 
		Example[] calculators = { new CalPlus(), new CalMinus() };
		for (Example ca : calculators) {
			System.out.println(ca.getClass().getSimpleName()+": "+ca.getResult(a,  b));
		}
		System.out.println();
		
		//방법2
		int plus=calc(new CalPlus(), a, b);
		System.out.println("두 수의 합: "+plus);
		
		int minus=calc(new CalMinus(), a, b);
		System.out.println("두 수의 차: "+minus);
	}
	
	public static int calc(Example obj, int a, int b) {
		return obj.getResult(a, b);
	}

}
