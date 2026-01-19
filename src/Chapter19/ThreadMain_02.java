package Chapter19;

public class ThreadMain_02 {
	public static void main(String[] args) {
		
		Thread_02 t = new Thread_02(); //0~9까지의 요소가 temp배열 방에 생성
		t.start(); //Thread1: 소요시간 10초
		
		//Thread2
		try {
			Thread.sleep(11000); //11초
			System.out.println("프로그램 종료");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
}
