package vezbe4;

public class testing {

	
	public static void main(String[] args)
	{
		Point p1 = new Point();
		
		
		p1.setX(50);
		p1.setY(20);
		
		Point p2 = new Point();
		
		p2.setX(40);
		p2.setY(30);
		
		System.out.println(p1.distance(p2));
		
		Line l1= new Line();
		
		l1.setStartPoint(p1);
		//l1.setEndPoint(new Point());
		System.out.println(l1.getStartPoint());
		System.out.println(l1.getEndPoint());
		System.out.println(l1.isSeleted());
		System.out.println(l1.getStartPoint().getX());
		
		
		Rectangle r1= new Rectangle(new Point(20,20),50,50);
		
		System.out.println(r1.toString());
		System.out.println(r1);
		
		System.out.println(r1.equals(r1));
		
		System.out.println("test");
		p1.equals(p1);
		p1.equals(p2);
		//p1.equals(ob);
		
	}
}
