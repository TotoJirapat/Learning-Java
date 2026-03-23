package toto;

import java.awt.Color;
import java.awt.Graphics;

public class Circle implements Shape  {
	private int pos_x;
	private int pos_y;
	private int radius;
	
	public Circle(int x, int y, int r) {
		pos_x = x;
		pos_y = y;
		radius = r;
	}
	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		g.setColor(new Color(0,0,255)); 
		g.drawOval(pos_x, pos_y, 2*radius, 2*radius);
		
	}
	@Override
	public void moveTo(int x, int y) {
		// TODO Auto-generated method stub
		pos_x=x;
		pos_y=y;
		
	}
	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return Math.PI*radius*radius;
	}
	
	

}
