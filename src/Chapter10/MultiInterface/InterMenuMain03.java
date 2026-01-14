package Chapter10.MultiInterface;

public class InterMenuMain03 implements Inter_Menu3{

	public static void main(String[] args) {
		InterMenuMain03 im = new InterMenuMain03();
		
		//부모(Inter_Menu3) = 자식(InterMenuMain03)
		Inter_Menu1 im1 = im; //업캐스팅
		Inter_Menu2 im2 = im; //업캐스팅
		Inter_Menu3 im3 = im; //업캐스팅
		System.out.println("-----Inter_Menu1-----");
		System.out.println(im1.jajang());
		System.out.println(im1.jjambbong());
		im1.show();
		
		System.out.println("-----Inter_Menu2-----");
		System.out.println(im2.tangsuyuck());
		
		System.out.println("-----Inter_Menu3-----");
		System.out.println(im3.boggembab());
	}

	@Override
	public String jajang() {
		return "하나 죽으면 아는 짜장면";
	}

	@Override
	public String jjambbong() {
		return "해장하세요.";
	}

	@Override
	public String tangsuyuck() {
		return "찹쌀 탕수육";
	}

	@Override
	public String boggembab() {
		return "후난식 볶음밥 강추!";
	}

}
