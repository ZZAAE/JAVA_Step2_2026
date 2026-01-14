package Chapter11;

class OutterRun{
	//익명의 클래스
	Runnable getRunnable(int i) {
		int num=100; //final
		
		return new Runnable() {
			
			@Override
			public void run() {
				//num=200;
				//i=10;
				
				System.out.println(i);
				System.out.println(num);
				
			}
		};
		
	}
}

public class AnonyMousInnerMain05 {

	public static void main(String[] args) {
		OutterRun a = new OutterRun();
		Runnable run = a.getRunnable(10);
		run.run();

	}

}
