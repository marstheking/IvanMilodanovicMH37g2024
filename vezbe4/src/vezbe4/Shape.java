package vezbe4;

public abstract class Shape implements Movable, Comparable<Shape> {
	
	protected boolean selected;
	
	public Shape()
	{}
	
	public Shape(boolean seleceted)
	{
		this.selected=selected;
	}
	
	public abstract boolean contains(int x,int y);

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	

}
