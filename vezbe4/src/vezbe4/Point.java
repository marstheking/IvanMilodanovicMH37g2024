package vezbe4;

public class Point {

	private int x;
	private int y;
	private boolean selected;
	
	
	
	public Point()
	{
		
	}
	
	public Point(int x, int y)
	{
		this.x=x;
		this.y=y;
	}
	
	public Point(int x, int y, boolean selected)
	{
		this(x,y);
		this.selected=selected;
	}
	
	public double distance(Point p)
	{
		int dx= x - p.getX();
		int dy = y -p.getY();
		System.out.println(dx);
		System.out.println(dy);
		return Math.sqrt(dx*dx + dy*dy);
		
	}
	
	public boolean contains(int x, int y)
	{
		return distance(new Point(x,y)) <= 2;
	}
	
	@Override
	public boolean equals(Object o)
	{
		if(o instanceof Point)
		{
			Point temp = (Point)o;
			if(this.x == temp.getX() && this.y == temp.getY())
			{
				return true;
			}
		}
		return false;
	}
	
	
	
	public double area(double x, double y)
	{
		return x*y;
	}
	
	/*@Override
	public String toString()
	{
		return String.format("(%s, %s)", x.getX(), y.getY());
		//return "(" + x + ", " + y + ")";
	}*/
	
	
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
