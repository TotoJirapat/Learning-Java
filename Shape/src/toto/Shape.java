package toto;

import java.awt.Graphics;

public interface Shape {
	public void draw(Graphics g);
	public void moveTo(int x, int y);
	public double getArea();

}
