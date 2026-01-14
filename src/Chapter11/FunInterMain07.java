package Chapter11;

public class FunInterMain07 {
	public void test() {
		new FunInter() {
			
			@Override
			public void printData() {
				System.out.println("목요일!");
			}
		}.printData(); //객체명 대신 메서드 호출
	}

	public static void main(String[] args) {
		FunInterMain07 f = new FunInterMain07();
		f.test();

	}

}
