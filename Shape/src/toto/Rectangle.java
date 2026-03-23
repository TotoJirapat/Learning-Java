package toto;

import java.awt.Color;
import java.awt.Graphics;

public class Rectangle implements Shape {
	private int pos_x;
	private int pos_y;
	private int width;
	private int height;
	
	public Rectangle(int x, int y, int w, int h) {
		pos_x = x;
		pos_y = y;
		width = w; 
		height = h;
	}

	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		g.setColor(new Color(0,0,200));
		g.drawRect(pos_x, pos_y, width, height);
		
	}

	@Override
	public void moveTo(int x, int y) {
		// TODO Auto-generated method stub
		pos_x = x;
		pos_y = y;
		
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return (width*height);
	}

}
