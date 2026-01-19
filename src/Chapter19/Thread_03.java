package Chapter19;

class MyThread extends Thread{
	
	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Thread "+Thread.currentThread().getName()+": "+i);
			try {
				Thread.sleep(500);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}

public class Thread_03 {
	public static void main(String[] args) {
		MyThread Thread1 = new MyThread();
		MyThread Thread2 = new MyThread();
		MyThread Thread3 = new MyThread();
		
		Thread1.start(); //Thread-0
		Thread2.start(); //Thread-1
		Thread3.start(); //Thread-2
	}
}
