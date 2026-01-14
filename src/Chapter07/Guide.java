package Chapter07;

import java.util.Scanner;

public class Guide {

	static String point;
	Guest[] guest; //String[] str=new String[5];
	Scanner scan;
	
	//생성자
	public Guide() {
		// TODO Auto-generated constructor stub
	}
	
	public Guide(int n) {
		//목적
		point="발리";
		//관광객수 만큼 메모리 참조 확보
		guest = new Guest[n]; //null
		
		//초기화
		for(int i=0;i<n;i++) {
			guest[i]=new Guest();
		}
	}
	
	public static String getPoint() {
		return point;
	}
	
	
}
