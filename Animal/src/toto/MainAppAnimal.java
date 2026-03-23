package toto;

public class MainAppAnimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		write(new Cat());
		write(new Dog());
	}
	public static void write(Animal a) {
		System.out.println(a.talk());
	}

}
