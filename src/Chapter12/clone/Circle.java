package Chapter12.clone;

public class Circle implements Cloneable{

	Point point;
	int radius;
	
	public Circle(int x, int y, int radius) {
		
		this.radius = radius;
		this.point = new Point(x, y);
	}

	@Override
	public String toString() {
		return "Circle [point=" + point + ", radius=" + radius + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	
	
	
	
}
