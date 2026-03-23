package toto;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;

public class ShapeFrame extends JFrame {
	private static Graphics gph;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShapeFrame frm = new ShapeFrame();
		frm.setSize(480, 300);
		frm.setVisible(true);
		gph = frm.getGraphics();
		gph.setColor(new Color(255,255,255));
		gph.fillRect(0, 0, 480, 300);
		Circle circle = new Circle(50, 50, 40);
		Rectangle rect = new Rectangle(50,150,100,80);
		drawShape(circle);
		printArea(circle, 200, 100);
		drawShape(rect);
		printArea(rect, 200, 200);
	}
	public static void drawShape(Shape sh) {
		sh.draw(gph);
	}
	public static void printArea(Shape sh,int x, int y) {
		String str = sh.getClass().getName()+ "area = "+sh.getArea();
		gph.drawString(str, x, y);
	}
	public void paint(Graphics g) {}
}
