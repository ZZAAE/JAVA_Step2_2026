package Chapter08;

public class ApplianceMain05 {

	public static void main(String[] args) {
		Appliance tv = new TV("SAMSUNG");

		tv.turnOn();
		System.out.println();
		
		Appliance washer = new Washer("LG");
		
		washer.turnOn();
		System.out.println();
		
		Appliance[] list = new Appliance[3];
		list[0]=new Washer("LG");
		list[1]=new TV("SAMSUNG");
		list[2]=new Washer("Daewoo");
		
		for(Appliance a:list) {
			a.turnOff();
		}
		
	}

}
