package Chapter07;

import java.lang.reflect.Method;
import java.util.Scanner;

import Chapter08.A03;

public class Tour04 extends A03{

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수: ");
		int n = scan.nextInt();
		
		
		//초기화를 통해서 참조 메모리 확보(Guide의 객체 개수)
		//guide.guest[0] ~ guide.geust[4]
		Guide guide = new Guide(n);
		
		System.out.println();
		System.out.println("관광객 등록");
		//이름 성별
		for(int i=0;i<n;i++) {
			System.out.print((i+1)+". 이름: ");
			String name = scan.next();
			guide.guest[i].setName(name);
			
			System.out.print((i+1)+". 성별: ");
			String gender = scan.next();
			guide.guest[i].setGender(gender);
		}
		
		System.out.println();
		
		while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();
			
			if(select == 1) {
				for(int a=0;a<n;a++) {
					System.out.println((a+1)+". 이름: "+guide.guest[a].getName());
					System.out.println((a+1)+". 성별: "+guide.guest[a].getGender());
					System.out.println();
				}
			}else if(select == 2) {
				System.out.println("현재 목적지: "+guide.getPoint());
				System.out.print("변경할 목적지 입력: ");
				String npoint = scan.next();
				guide.point = npoint;
				System.out.println("-------------------------------");
			}else if(select == 3) {
				break;
			}
			
		}//while
		System.out.println("프로그램 종료");
		
	

		}
}
