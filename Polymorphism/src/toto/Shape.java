package toto;

public abstract class Shape {
	protected String color;
	public Shape(){
		this.color = "Unknows";
	}
	public Shape(String color){
		this.color = color;
	}
	public String getColor(){
		return color;
	}
	public abstract double getArea();
	public abstract double getPrimeter();
	@Override
	public String toString() {
		return "Shape [color=" + color + "]";
	}
	
	

}
