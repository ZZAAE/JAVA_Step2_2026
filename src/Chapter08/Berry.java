package Chapter08;

//상속
public class Berry extends Fruit{
	
	private String name;
	private String size;
	
	public void Set2(String a, String b) {
		name = a;
		size = b;
	}
		
	public void Disp2() {
		System.out.println("과일이름: "+ name);
		System.out.println("크기: "+ size);
	}	
}
