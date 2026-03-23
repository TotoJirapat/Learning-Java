package toto;

public class Circle extends Shape {
	private double radius;
	
	public Circle(double radius) {
		super();
		this.radius = radius;
	}
	public Circle(double radius, String color){
		super(color);
		this.radius = radius;
	}
	public double getRadius(){
		return radius;
	}
	
	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return Math.PI * radius * radius;
	}

	@Override
	public double getPrimeter() {
		// TODO Auto-generated method stub
		return 2 * Math.PI * radius; 
	}
	@Override
	public String toString() {
		return "Circle" + radius;
	} 
	

}
