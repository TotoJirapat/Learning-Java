package toto;

public class Rectangle extends Shape {
	protected double width;
	protected double length;
	
	public Rectangle(double width, double length){
		super();
		this.width = width;
		this.length = length;
	}
	public Rectangle(double width, double length, String color){
		super(color);
		this.width = width;
		this.length = length;
	}
	public double getWidth(){
		return width;
	}
	public double getLength(){
		return length;
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return width * length;
	}

	@Override
	public double getPrimeter() {
		// TODO Auto-generated method stub
		return 2 * (width + length);
	}
	@Override
	public String toString() {
		return "Rectangle" + width +  length ;
	}
	

}
