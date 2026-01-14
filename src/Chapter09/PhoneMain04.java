package Chapter09;

public class PhoneMain04 {

	public static void main(String[] args) {
		SmartPhone p = new SmartPhone("홍길동");
		System.out.println(p.owner+"님");
		p.turnOn();
		p.intersearch();
		p.turnOff();

	}

}
