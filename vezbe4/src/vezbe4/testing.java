package vezbe4;

public class testing {

	
	public static void main(String[] args)
	{
		geometrija p1 = new geometrija();
		
		
		p1.setX(50);
		p1.setY(20);
		
		geometrija p2 = new geometrija();
		
		p2.setX(40);
		p2.setY(30);
		
		//System.out.println(p1.distance(p2));
		
		Line l1= new Line();
		
		l1.setStartPoint(p1);
		//l1.setEndPoint(new Point());
		System.out.println(l1.getStartPoint());
		System.out.println(l1.getEndPoint());
		System.out.println(l1.isSeleted());
		System.out.println(l1.getStartPoint().getX());
		
	}
}
