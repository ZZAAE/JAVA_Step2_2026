package Chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableStudentMain_03 {

	public static void main(String[] args) {
		List<Student> students = new ArrayList<Student>();
		
		students.add(new Student("Alice", 90));
		students.add(new Student("Bob", 68));
		students.add(new Student("Charlie", 77));
		
		//Comparable을 사용한 정렬메서드
		Collections.sort(students);
		
		for(Student student : students) {
			System.out.println(student);
		}

	}

}
