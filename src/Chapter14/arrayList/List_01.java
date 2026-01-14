package Chapter14.arrayList;

import java.util.ArrayList;
import java.util.List;

public class List_01 {
	public static void main(String[] args) {
		
		//ArrayList<String> student = new ArrayList<String>();
		List<String> student = new ArrayList<String>();
		
		student.add("Alice");
		student.add("Bob");
		student.add("Charlie");
		student.add("Diana");
		
		//학생 출력
		System.out.println("------------Student List------------");
		for(String a:student) {
			System.out.println(a);
		}
		//특정 학생을 제거
		student.remove("Bob");
		//학생 출력
		System.out.println("==After remove Bob==");
		for(String a:student) {
			System.out.println(a);
		}
	}

	
}
