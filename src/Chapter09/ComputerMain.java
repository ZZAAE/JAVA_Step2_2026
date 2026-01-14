package Chapter09;

public class ComputerMain {

	public static void main(String[] args) {
		
		//추상클래스는 객체를 만들 수 없다.
		//Computer c1 = new Computer();
		//Computer c2 = new NoteBook();
		
		Computer c3 = new DeskTop();
		
		c3.display();
		c3.typing();
		
		Computer c4 = new MyNoteBook();
		c4.display();
		c4.typing();
		
		

	}

}
