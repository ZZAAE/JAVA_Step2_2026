package Chapter14.stack;

import java.util.ArrayList;

class myStack {
	
	private ArrayList<String> arrayStack = new ArrayList<String>();
	
	public void push(String data) {
		arrayStack.add(data);
	}//push
	
	public String pop() {
		int len=arrayStack.size();
		
		if(len == 0 ) {
			System.out.println("스택이 비어 있음.");
			return null;
		}
		return (arrayStack.remove(len-1));
	}

	@Override
	public String toString() {
		return arrayStack.toString();
	}
	
	
}

public class StackTest02 {
	public static void main(String[] args) {
		myStack stack = new myStack();
		stack.push("A");
		stack.push("B");
		stack.push("C");
		//ArrayList
		System.out.println(stack);
		
		//pop
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.toString());
		System.out.println(stack.pop());
		
		//출력 데이터 모두 삭제되어 자료 없음
		System.out.println(stack.toString());
	}
	
	
}
