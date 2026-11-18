package vezbe4;

public class Line {

	
	private Point startPoint;
	private Point endPoint;
	private boolean selected;
	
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
}
