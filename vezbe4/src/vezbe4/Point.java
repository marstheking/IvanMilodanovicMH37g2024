package vezbe4;

import java.awt.Graphics;

public class Point extends Shape {

	private int x;
	private int y;
	
	//private boolean selected;
	
	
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
	
	@Override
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
	
	@Override
	public void draw(Graphics g) {
		g.drawLine(x+3,y,x-3,y);
		g.drawLine(x,y+3,x,y-3);
		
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

	@Override
	public void moveTo(int x, int y) {
		this.x=x;
		this.y=y;
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		x+=byX;
		y+=byY;
		
	}

	@Override
	public int compareTo(Shape o) {
		if(o instanceof Point)
		{
			Point temp=(Point) o;
			return(int) (distance(new Point(0,0))-(temp.distance(new Point(0,0))));
		}
		return 0;
	}

	
	
	
	
}
