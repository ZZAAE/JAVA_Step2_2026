package Chapter13;

public class GenericContainerMain04 {

	public static void main(String[] args) {
		//문자열 아이템을 저장하는 객체(StringContainer)
		GenericContainer<String> stringContainer = new GenericContainer<String>(5);
		
		stringContainer.addItem("Apple");
		stringContainer.addItem("Banana");
		stringContainer.addItem("Cherry");
		
		//타입제한으로 사용 불가능
		String[] intString = { "1", "2", "3", "4", "5" };
		//System.out.println("String of int array: "+stringContainer.sum(intString));
		
		
		stringContainer.printItem();

		GenericContainer<Integer> integerContainer = new GenericContainer<Integer>(5);
		
		integerContainer.addItem(100);
		integerContainer.addItem(200);
		integerContainer.addItem(300);
		
		integerContainer.printItem();
		
		Integer[] intArray = { 1, 2, 3, 4, 5 };
		System.out.println("Sum of int array: "+integerContainer.sum(intArray));
		
		GenericContainer<Double> doubleContainer = new GenericContainer<Double>(5);
		
		doubleContainer.addItem(100.0);
		doubleContainer.addItem(200.0);
		doubleContainer.addItem(300.0);
		
		doubleContainer.printItem();
		
		Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4, 5.5 };
		System.out.println("Double of int array: "+doubleContainer.sum(doubleArray));
		
	}

}
