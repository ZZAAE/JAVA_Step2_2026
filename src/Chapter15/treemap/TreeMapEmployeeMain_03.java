package Chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapEmployeeMain_03 {

	public static void main(String[] args) {
		TreeMap<Integer, Employee> treeMap = new TreeMap<Integer, Employee>();
		
		treeMap.put(1001, new Employee("홍길동", 32));
		treeMap.put(1003, new Employee("장발장", 26));
		treeMap.put(1007, new Employee("동동이", 46));
		treeMap.put(1002, new Employee("앨리스", 36));
		
		for(Map.Entry<Integer, Employee> entry:treeMap.entrySet()) {
			System.out.println(entry.toString());
		}
		
		//특정 학생 조회
		Integer employeeId=1003;
		System.out.println("\n"+employeeId+"사원의 정보 : "+treeMap.get(employeeId));

	}

}
