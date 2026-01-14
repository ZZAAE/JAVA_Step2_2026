package Chapter08;

public class StudentMain {

	public static void main(String[] args) {
		Student obj = new Student("홍길동", "서울시", 217793);
		
		System.out.println("이름: "+obj.name);
		System.out.println("사는 곳: "+obj.ssn);
		System.out.println("학번: "+obj.studentNo);

	}

}
