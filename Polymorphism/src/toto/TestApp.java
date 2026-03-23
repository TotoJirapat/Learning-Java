package toto;

public class TestApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape circle = new Circle(5.0,"Red");
		Shape rectangle = new Rectangle(4.0, 6.0, "Blue");
		Shape square = new Square(3.0,"Green");
		System.out.println(circle);
		System.out.println("Area: " + circle.getArea());
		System.out.println("Perimeter: " + circle.getPrimeter());
		System.out.println(rectangle);
		System.out.println("Area: " + rectangle.getArea());
		System.out.println("Perimeter: " + rectangle.getPrimeter());
		System.out.println(square);
		System.out.println("Area: " + square.getArea());
		System.out.println("Perimeter: " + square.getPrimeter());

	}

}
