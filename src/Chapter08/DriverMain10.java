package Chapter08;

public class DriverMain10 {
	public static void main(String[] args) {
		
		Driver driver = new Driver();
		driver.drive(new Bus());
		System.out.println();
		
		driver.drive(new Taxi());
	}
}
