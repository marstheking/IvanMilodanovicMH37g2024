package vezbe4;

public class Donut extends Circle {
	
	private int innerRadius;
	private boolean selected;
	
	
	public Donut()
	{
		
	}
	
	public Donut(Point center, int radius, int innerRadius)
	{
		super(center,radius);
		this.innerRadius=innerRadius;
	}
	
	public Donut(Point center, int radius, int innerRadius, boolean selected)
	{
		this(center,radius,innerRadius);
		this.selected=selected;
		
	}
	
	@Override
	public double area()
	{
		return super.area() - innerRadius*innerRadius*Math.PI;
	}
	
	@Override
	public boolean contains(int x, int y)
	{
		Point click = new Point(x,y);
		return super.contains(x,y) && center.distance(center)>= innerRadius;
	}
	
	@Override
	public boolean contains(Point click)
	{
		return contains(click.getX(),click.getY());
	}
	
	/*@Override
	public String toString()
	{
		
	}*/
	
	
	/*@Override
	public boolean equals()
	{
		
	}*/

	public int getInnerRadius() {
		return innerRadius;
	}

	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}

}
