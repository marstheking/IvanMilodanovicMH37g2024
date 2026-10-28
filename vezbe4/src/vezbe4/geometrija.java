package vezbe4;

public class geometrija {

	private int x;
	private int y;
	private boolean selected;
	
	//public double distance(geometrija p1);
	
	public double area(double x, double y)
	{
		return x*y;
	}
	
	
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public boolean isSelected() {
		return selected;
	}
	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	
	
}
