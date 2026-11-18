package vezbe4;

public abstract class Shape {
	
	protected boolean selected;
	
	public Shape()
	{}
	
	public Shape(boolean seleceted)
	{
		this.selected=selected;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	

}
