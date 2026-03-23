package toto;

public class Cake {
	protected String flavor;
	
	public Cake(String flavor) {
		this.flavor = flavor;
	}
	
	public void bake() {
		System.out.println("The cake is baking and it's flavor is" + flavor + ".");
	}
	public void frost(){
		System.out.println("The cake is now has frosting.");
	}
	public void putTopping(String topping){
		System.out.println("The cake is topped with" + topping +".");
	}
 
}
