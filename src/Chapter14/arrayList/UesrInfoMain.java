package Chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class UesrInfoMain {
	
	public static void main(String[] args) {
		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();
		Scanner scan = new Scanner(System.in);
		
		UserInfo u;
		
		
		while(true) {
			u = new UserInfo();
			System.out.println("아이디 생성(exit입력시 종료): ");
			String id = scan.next();
			if(id.equals("exit")) {
				System.out.println("프로그램 종료");
				return;
			}
			u.setId(id);
			System.out.println("패스워드 입력:  ");
			int pwd = Integer.parseInt(scan.next());
			u.setPwd(pwd);
			
			arr.add(u);
			
			Iterator<UserInfo> uii = arr.iterator();
			while(uii.hasNext()) {
				u = uii.next();
				System.out.println(u.getId());
				System.out.println(u.getPwd());
				System.out.println();
			}
			
			System.out.println("---------------------");
			
		}

	}

}
