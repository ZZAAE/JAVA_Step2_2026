package Chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorEmployeeMain {

	public static void main(String[] args) {
		List<Employee> employee = new ArrayList<Employee>();
		
		employee.add(new Employee("Alice", 23));
		employee.add(new Employee("Charlie", 34));
		employee.add(new Employee("Bob", 45));
		
		Collections.sort(employee, new NameComparator());
		
		System.out.println("이름을 오름차순으로 정렬");
		for(Employee em:employee) {
			System.out.println(em);
		}
		System.out.println();
		
		Collections.sort(employee, new AgeComparator());
		
		System.out.println("나이를 오름차순으로 정렬");
		for(Employee em:employee) {
			System.out.println(em);
		}
		System.out.println();

	}

}
