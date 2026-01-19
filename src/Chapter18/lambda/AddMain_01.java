package Chapter18.lambda;

public class AddMain_01 {

	public static void main(String[] args) {
		// Lambda: 메서드 이름이 없음 -> 매개변수를 활용한 수행문만 존재
		Add addm = (x, y) -> x+y;
		addm.add(3, 5);

	}

}
