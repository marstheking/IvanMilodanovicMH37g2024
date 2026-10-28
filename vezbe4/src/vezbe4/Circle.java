package vezbe4;

public class Circle {
	
	private geometrija center;
	private double radius;
	private boolean selected;
	
	public geometrija getCenter() {
		return center;
	}
	public void setCenter(geometrija center) {
		this.center = center;
	}
	public double getRadius() {
		return radius;
	}
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	public double area(double r)
	{
		return r*r*3.14;
	}
	
	

}
