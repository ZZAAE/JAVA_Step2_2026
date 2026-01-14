package Chapter08;

public class ChildMain06 {

	public static void main(String[] args) {
		Child child = new Child();
		
		child.method1(); //부모꺼
		child.method2(); //내꺼
		child.method3(); //내꺼
		System.out.println();
		
		Parent parent1 = child;
		parent1.method1(); //부모꺼
		parent1.method2(); //자식꺼
		System.out.println();
		
		Parent parent2 = new Parent();
		parent2.method1(); //부모꺼
		parent2.method2(); //자식꺼
		System.out.println();
		

	}

}
