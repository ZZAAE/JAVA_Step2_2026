package Chapter18.lambda;

import javax.management.monitor.StringMonitorMBean;


public class StringConCatImple implements StringConcat {

	@Override
	public void makeString(String s1, String s2) {
		System.out.println(s1 + ", "+s2);
		
	}

}
