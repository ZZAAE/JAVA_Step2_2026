package Chapter07;

public class StudentMain {
	public static void main(String[] args) {
		// studentLee에 이수정으로 설정후 serialNum과 StudentName 출력
		
		Student03 studentLee = new Student03();
		studentLee.setStudentName("이수정");
		System.out.println("학번: "+studentLee.getSerialNum()+" 이름: "+studentLee.getStudentName());
	
		System.out.println();
		Student03 studentKim = new Student03();
		studentKim.setStudentName("김우성");
		System.out.println("학번: "+studentKim.getSerialNum()+" 이름: "+studentKim.getStudentName());
		
		System.out.println();
		Student03 studentPark = new Student03();
		studentPark.setStudentName("박지성");
		System.out.println("학번: "+studentPark.getSerialNum()+" 이름: "+studentPark.getStudentName());
	}
}
