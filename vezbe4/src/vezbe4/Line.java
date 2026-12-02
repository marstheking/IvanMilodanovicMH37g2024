package vezbe4;

import java.awt.Graphics;

public class Line extends Shape {

	
	private Point startPoint;
	private Point endPoint;
	
	
	public Line()
	{
	}
	
	public Line(Point startPoint, Point endPoint)
	{
		this.startPoint=startPoint;
		this.endPoint=endPoint;
	}
	public Line(Point startPoint, Point endPoint, boolean selected)
	{
		this(startPoint,endPoint);
		this.selected=selected;
	}
	
	@Override
	public void draw(Graphics g) {
		g.drawLine(startPoint.getX(),startPoint.getY(),endPoint.getX(),endPoint.getY());
		
	}

	
	public double lenght()
	{
		return startPoint.distance(endPoint);
	}
	
	public boolean contains(int x, int y)
	{
		Point click = new Point(x,y);
		return (lenght()- (startPoint.distance(click) + endPoint.distance(click))) <=2;
	}
	
	@Override
	public void moveTo(int x, int y) {
		
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		startPoint.moveBy(byX, byY);
		endPoint.moveBy(byX, byY);
		
	}
	
	@Override
	public String toString()
	{
		return String.format("(%s, %s) -> (%s,%s)", startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());
		//return "(" + x + ", " + y + ")";
	}
	
	
	public Point getStartPoint()
	{
		return startPoint;
	}
	
	public void setStartPoint(Point startPoint)
	{
		this.startPoint=startPoint;
	}

	public Point getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}
	
	public boolean isSeleted()
	{
		return selected;
	}

	@Override
	public int compareTo(Shape o) {
		if(o instanceof Line)
		{
			Line temp=(Line)o;
			return (int) (lenght()-temp.lenght());
		}
		return 0;
	}

	
	
}
