package vezbe4;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JFrame;

public class Drawing extends JPanel {

	public static void main(String[] args)
	{
		
		Drawing drawing= new Drawing();
		
		JFrame frame = new JFrame();
		frame.setSize(800,600);
		frame.setLocationRelativeTo(null);
		frame.setContentPane(drawing);
		frame.setVisible(true);
	}
	
	public void paint(Graphics g)
	{
		ArrayList<Shape> shapes = new ArrayList<Shape>();
		
		Point p= new Point(300,300);
		Line l= new Line(new Point(400,300),new Point(500,200));
		Rectangle r= new Rectangle(new Point(100,100),100,100);
		Circle c= new Circle(new Point(150,150),50);
		Donut d= new Donut(new Point(450,150),50,25);
		shapes.add(p);
		shapes.add(l);
		shapes.add(r);
		shapes.add(c);
		shapes.add(d);
		
		g.setColor(Color.blue);
		Iterator<Shape> it = shapes.iterator();
		
		shapes.get(2).draw(g);
		
		shapes.get(shapes.size()-1).draw(g);
		
		shapes.remove(1);
		
		shapes.get(1).draw(g);
		
		shapes.get(3).draw(g);
		
		shapes.add(3, new Line(new Point(300,150),p));
		
		
		
		
		
		
		/*
		for(Shape s: shapes)
		{
			s.draw(g);
		}
		
		Iterator<Shape> it = shapes.iterator();
		while(it.hasNext())
		{
			Shape selectedE1 = it.next();
			selectedE1.moveBy(10,0);
			selectedE1.draw(g);
		}
		
		g.setColor(Color.blue);
		
		p.draw(g);
		l.draw(g);
		
		g.setColor(Color.red);
		r.draw(g);
		c.draw(g);
		d.draw(g);*/
	}
}
