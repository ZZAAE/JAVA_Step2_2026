package Chapter15.treemap;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapComparator_02 {

	public static void main(String[] args) {
		
		//Comparator 사용: key 내림차순
		TreeMap<Integer, Integer> scroreMap = new TreeMap<>(Comparator.reverseOrder());

		scroreMap.put(1003, 85);
		scroreMap.put(1001, 66);
		scroreMap.put(1002, 32);
		
		System.out.println("전체 출력: "+scroreMap);
		
		//TreeMap 메서드
		System.out.println("가장 큰 학생 번호: "+scroreMap.firstKey());
		System.out.println("가장 작은 학생 번호: "+scroreMap.lastKey());
	}

}
