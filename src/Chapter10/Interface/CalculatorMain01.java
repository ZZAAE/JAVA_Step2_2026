package Chapter10.Interface;

public class CalculatorMain01 {

	public static void main(String[] args) {
		
		int num1 = 10;
		int num2 = 5;
		
		Calc a = new CompleteCalc2();
		System.out.println("----default Method----");
		a.description(); // 재정의된 메서드 호출
		System.out.println();
		
		System.out.println("----static Method----");
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("1~5까지의 합: " + Calc.total(arr)); // 정적 메서드 호출
		System.out.println();
		
		System.out.println("----interface Method----");
		System.out.println("num1 + num2: " + a.add(num1, num2));
		System.out.println("num1 - num2: " + a.substaract(num1, num2));
		System.out.println("num1 X num2: " + a.times(num1, num2));
		System.out.println("num1 / num2: " + a.divide(num1, num2));
		System.out.println();
		
		System.out.println("----child Method----");
		CompleteCalc2 a2 = new CompleteCalc2();
		a2.showInfo();
	}

}
