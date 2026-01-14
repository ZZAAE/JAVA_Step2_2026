package Chapter12.wrapper;

public class BoxingUnBoxingMain02 {

	public static void main(String[] args) {
		Integer obj1 = new Integer(100);
		Integer obj2 = new Integer(200);
		Integer obj3 = Integer.valueOf(300);
		
		Integer sum = obj1+obj2;
		Integer total = obj2+obj3;
		
		System.out.println(sum);
		System.out.println(total);
		
		Integer obj = 100;
		System.out.println("value: "+obj.intValue()); //언박싱
		
		int value1 = obj1.intValue();
		int value2 = obj2.intValue();
		int value3 = obj3.intValue();
		
		Integer sum1 = value1+value2;
		Integer total1 = value2+value3;
		
		System.out.println(sum1);
		System.out.println(total1);
		

	}

}
