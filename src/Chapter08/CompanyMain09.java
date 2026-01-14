package Chapter08;

public class CompanyMain09 {

	public static void main(String[] args) {
		//Employee 객체 생성후 메서드 사용
		Employee employee = new Employee("홍길동", 3000);
		employee.work();
		employee.getInfo();
		System.out.println();
		
		//Manager 객체 생성후 메서드 사용
		Manager manager = new Manager("이감순", 5000, "인사");
		manager.work();
		manager.getInfo();
		manager.approvalLeave("홍길동");
		System.out.println();
		
		//상속 개념이 보이게 객체 생성후 메서드 사용
		Employee me = new Manager("유장장", 4000, "생산");
		me.work();
		me.getInfo();
		System.out.println();

	}

}
