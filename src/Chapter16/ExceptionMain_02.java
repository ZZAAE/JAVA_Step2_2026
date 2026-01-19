package Chapter16;

public class ExceptionMain_02 {

	public static void main(String[] args) {
		
		int var = 50;
		int data = 0;
		
		try {
			System.out.println(var/data);
		}  catch (NumberFormatException | ArithmeticException e) {
			System.out.println("예외 발생"); System.out.println(e.getMessage()); 
		} catch (Exception e) {
			System.out.println("예외 발생");
			System.out.println(e.getMessage());
		}
			System.out.println("프로그램 종료");

	}

}
