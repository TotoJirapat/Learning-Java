package toto;

public class Square extends Rectangle {
	public Square(double side) {
		super(side,side);
	}
	
	public Square(double side, String color) {
		super(side,side,color);
	}
	
	public double getSide() {
		return width;
	}

	@Override
	public String toString() {
		return "Square" + getSide();
	}
	

}
