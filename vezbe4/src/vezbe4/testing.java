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
		//p1.equals(p1);
		//p1.equals(p2);
		//p1.equals(ob);
		
		
		
		Point click= new Point(50,50);
		System.out.println(r1.contains(click));
		
		Circle c1 = new Circle(new Point(30,30),30);
		System.out.println(c1.contains(click));
		
		
		
		Donut d1= new Donut(new Point(50,50),100,30);
		/*System.out.println("centar kruga je " + d1.getCenter());
		System.out.println("radijus kruga je " + d1.getRadius());
		System.out.println("povrsina kruga je " + d1.area());
		
		
		
		System.out.println(d1 instanceof Donut);
		System.out.println(d1 instanceof Circle);
		System.out.println(d1 instanceof Object);*/
		
		l1.setEndPoint(p2);
		System.out.println(l1);
		l1.moveBy(50, 50);
		System.out.println(l1);
		
		
		
		
		int niz[]= new int[10];
		
		for(int i=0;i<10;i++)
		{
			niz[i]=i+1;
			niz[i]*=5;
		}
		for(int i=0;i<10;i++)
		{
			System.out.print(niz[i] + " ");
		}
		
		
		
		
		
		
		
		
		
		
		
	}
}
