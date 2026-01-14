package Chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {

	public void personMgr() {

		int select;
		Person p;

		// Person객체들만 저장할 ArrayList
		ArrayList<Person> personarr = new ArrayList<Person>();
		
		

		while (true) {// add, remove, Iterator
			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료: ");

			Scanner scan = new Scanner(System.in);
			select = scan.nextInt();
			switch (select) {
			case 1:
				p = new Person();
				System.out.println("이름 입력 >");
				p.setName(scan.next());
				System.out.println("나이 입력 >");
				p.setAge(Integer.parseInt(scan.next()));
				System.out.println("전화번호 입력 >");
				p.setTel(scan.next());
				personarr.add(p);
				System.out.println("회원가입 완료");
				break;
			case 2:
				//Iterator<Person> v1 = personarr.iterator();
				System.out.println("삭제할 고객 이름 입력 >");
				String name = scan.next();
				
				for(int i=0;i<personarr.size();i++) {
					if(personarr.get(i).getName().equals(name)) {
						personarr.remove(i);
						System.out.println(name+"님의 정보가 삭제 되었습니다.");
					}else {
						if(i+1 == personarr.size()) {
							System.out.println(name+"님의 정보는 존재하지 않는 정보입니다.");
						}
					}
				}
				
				/*
				 * while(v1.hasNext()) { Person pp = (Person) v1.next();
				 * if(pp.getName().equals(name)) { v1.remove(); System.out.println("삭제 완료"); } }
				 */
				break;
			case 3:
				System.out.println("---정보를 출력합니다--");
				System.out.println("등록인원은 " + personarr.size() + "명");
				Iterator<Person> v2 = personarr.iterator();
				int num=1;
				while(v2.hasNext()) {
					p = v2.next();
					System.out.println("고객"+num++);
					System.out.println("이름: "+p.getName());
					System.out.println("나이: "+p.getAge());
					System.out.println("번호: "+p.getTel());
					System.out.println();
				}
				break;
			default:
				System.out.println("프로그램 종료");
				return;
			}
		}

	}
}
