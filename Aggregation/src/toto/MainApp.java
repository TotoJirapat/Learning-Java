package toto;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Course c1 = new Course("Data Structures","CS101");
		Course c2 = new Course("Artificial", "CS102");
		Course c3 = new Course("Machine Learning", "CS103");
		Course c4 = new Course("Datadase", "CS104");
		
		Professor p1 = new Professor("Dr.Smith", 201);
		Professor p2 = new Professor("Dr.Johnson", 202);
		Professor p3 = new Professor("Dr.Williams", 203);
		
		p1.assignCourse(c1);
		p1.assignCourse(c2);
		
		p2.assignCourse(c2);
		p2.assignCourse(c3);
		
		p3.assignCourse(c4);
		
		University uni = new University("Global Tech University");
		
		uni.addProfessor(p1);
		uni.addProfessor(p2);
		uni.addProfessor(p3);
		
		uni.showUniversityDetails();
		

	}

}
