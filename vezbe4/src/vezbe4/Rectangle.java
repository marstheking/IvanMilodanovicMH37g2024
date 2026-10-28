package vezbe4;

public class Rectangle {

	
	private geometrija upperLeft;
	private double width;
	private double height;
	private boolean selected;
	
	
	public geometrija getUpperLeft() {
		return upperLeft;
	}
	public void setUpperLeft(geometrija upperLeft) {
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
