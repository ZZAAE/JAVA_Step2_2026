package Chapter08;

public class C extends A03{
	
		public C() {
			super(); //A클래스의 생성자
			field="value";
			method();
		}
		
		public static void main(String[] args) {
			C c = new C();
			c.method();
			
		}
	}

