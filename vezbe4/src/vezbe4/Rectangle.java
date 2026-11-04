package vezbe4;

public class Rectangle {

	
	private Point upperLeft;
	private double width;
	private double height;
	private boolean selected;
	
	public Rectangle(Point upperLeft,double width, double height)
	{
		this.upperLeft=upperLeft;
		this.width=width;
		this.height=height;
	}
	
	public Rectangle(Point upperLeft,double width, double height, boolean selected)
	{
		this(upperLeft,width, height);
		this.selected=selected;
		
	}
	
	/*@Override
	public String toString()
	{
		return String.format("(%s, %s, %s)", upperLeft.getX(), width.getY(), height.getX());
	}*/
	
	
	public Point getUpperLeft() {
		return upperLeft;
	}
	public void setUpperLeft(Point upperLeft) {
		this.upperLeft = upperLeft;
	}
	
	
	public double getHeight() {
		return height;
	}
	
	public void setHeight(double height) {
		this.height = height;
	}
	
	public boolean isSelected() {
		return selected;
	}
	
	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	
	public boolean isSeleted()
	{
		return selected;
	}
	
	
	
	
}
