package vezbe4;

public class Line {

	
	private geometrija startPoint;
	private geometrija endPoint;
	private boolean selected;
	
	/*public double lenght()
	{
		//return startPoint.distance(endPoint);
	}*/
	
	
	public geometrija getStartPoint()
	{
		return startPoint;
	}
	
	public void setStartPoint(geometrija startPoint)
	{
		this.startPoint=startPoint;
	}

	public geometrija getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(geometrija endPoint) {
		this.endPoint = endPoint;
	}
	
	public boolean isSeleted()
	{
		return selected;
	}
}
