package Chapter08;

public class Manager extends Employee{
	String department;
	
	public Manager(String name, int salary, String department) {
		super(name, salary);
		this.department = department;
	}

	@Override
	public void work() {
		System.out.println(name+"팀장이 "+department+" 부서를 관리하고 있습니다.");
	}
	
	public void approvalLeave(String employeename) {
		System.out.println(name+"팀장이 "+employeename+" 부서의 휴가를 승인했습니다.");		
	}
	
}
