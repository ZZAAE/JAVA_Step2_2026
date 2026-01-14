package Chapter15.hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MemberHashMap {
	
	
	HashMap<Integer, String> hashMap;
	
	//생성자(HashMap 참조 메모리 확보)
	public MemberHashMap() {
		hashMap = new HashMap<Integer, String>();
	}
	
	public void addMember(Member member) {
		hashMap.put(member.memberId(),  member.memberName());
	}
	
	public void showAllMember() {
		/*
		 * for(Map.Entry<Integer, String> entry:hashMap.entrySet()) {
		 * System.out.println("학번: "+entry.getKey()+" 이름: "+entry.getValue());
		 * 
		 * }
		 */
		
		Iterator<Integer> ir = hashMap.keySet().iterator();
		while(ir.hasNext()) {
			int key = ir.next();
			String member = hashMap.get(key);
			System.out.println(member);
		}
	}
	
	public boolean removeMember(int Id) {
		while(hashMap.containsKey(Id)) {
			hashMap.remove(Id);
			return true;
		}
		System.out.println("아이디가 존재하지 않습니다.");
		return false;
	}
}
