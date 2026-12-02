package vezbe4;

import java.awt.Graphics;

public class Rectangle extends Shape {

	
	private Point upperLeft;
	private double width;
	private double height;
	
	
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
	
	@Override
	public void draw(Graphics g) {
		g.drawRect(upperLeft.getX(),upperLeft.getY(),(int)width,(int)height);
		
	}
	
	/*@Override
	public String toString()
	{
		return String.format("(%s, %s, %s)", upperLeft.getX(), width.getY(), height.getX());
	}*/
	
	public boolean contains(int x, int y)
	{
		return
		(x >= upperLeft.getX() && x <= upperLeft.getX() + width)
		&&
		(y>= upperLeft.getY() && y<= upperLeft.getY() + height);
	}
	
	public boolean contains(Point click)
	{
		return contains(click.getX(), click.getY());
	}
	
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

	@Override
	public void moveTo(int x, int y) {
		upperLeft.moveTo(x, y);
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		upperLeft.moveBy(byX, byY);
		
	}

	@Override
	public int compareTo(Shape o) {
		// TODO Auto-generated method stub
		return 0;
	}

	

	/*@Override
	public int compareTo(Shape o) {
		if(o instanceof Rectangle)
		{
			Rectangle temp= (Rectangle) o;
			return (int) (area()-temp.area());
		}
		return 0;
	}*/
	
	
	
	
}
