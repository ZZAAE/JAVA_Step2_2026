package Chapter09;

public class CarMain {

	public static void main(String[] args) {
		do1(new AICar());
		System.out.println();
		do1(new ManualCar());

	}
	
	public static void do1(Car a) {
		a.run();
	}

}
