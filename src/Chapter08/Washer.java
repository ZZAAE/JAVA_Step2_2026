package Chapter08;

public class Washer extends Appliance{
	
	public Washer(String brand) {
		super(brand);
	}

	@Override
	void turnOn() {
		super.turnOn();
		System.out.println("세탁기 전원을 켭니다.");
	}
	
	
}
