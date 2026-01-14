package Chapter10.Interface;

public class SmartTelevision03 {

	public static void main(String[] args) {
		SmartTelevision s = new SmartTelevision();
		s.turnOn();
		s.setVolume(5);
		s.setVolume(10);
		s.search("www.naver.com");
		s.setVolume(13);
		s.setVolume(2);
		s.setVolume(-2);
		s.turnOff();
		
		System.out.println();
		
		Remote r = s;
		r.turnOn();
		r.setVolume(5);
		r.turnOff();
		
		System.out.println();
		
		Searchble rs = s;
		rs.search("www.google.com");

	}

}
