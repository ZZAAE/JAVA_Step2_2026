package Chapter11;

public class StaticInner03 {
	
	//멤버변수
	int a=10; //stack
	private int b=100; //class 내부에서만 사용 가능
	static int c=200; //Metaspace
	
	//생성자
	//메서드
	
	//내부 클래스 //Metaspace
	static class Inner{
		
		//필드
		static int d = 1000;
		
		public void printData() {
			//System.out.println("MetaSpace 영역이 아니므로 사용 불가능"+a);
			//System.out.println("MetaSpace 영역이 아니므로 사용 불가능"+b);
			System.out.println("MetaSpace 영역이므로 사용 가능!"+c);
			System.out.println("MetaSpace 영역이므로 사용 가능!"+d);
		}
	}

	public static void main(String[] args) {
		
		Inner inner = new Inner();
		inner.printData();

	}

}
