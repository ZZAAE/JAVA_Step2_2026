package Chapter18.lambda;

@FunctionalInterface
interface MyFuntionInterface {
	
	void showMsg(String message);
}

public class LambdaMain_03 {

	public static void main(String[] args) {
		MyFuntionInterface f = s -> System.out.println(s);
		
		//#1
		f.showMsg("람다식 생성");
		
		//#2
		showMyMsg(f);

	}
	
	public static void showMyMsg(MyFuntionInterface f) {
		f.showMsg("매개 변수로 사용되는 람다식");
	}

}
