package toto;

import java.util.ArrayList;
import java.util.List;

public class Professor {
	private String name;
	private int professorId;
	private List<Course> courses;
	
	public Professor(String name, int professorId) {
		this.name = name;
		this.professorId = professorId;
		this.courses = new ArrayList<>();
	}
	
	public void assignCourse(Course course) {
		courses.add(course);
	}
	
	public void showProfessorDetails() {
		System.out.println("Professor ID:"+ professorId);
		System.out.println("Name"+name);
		System.out.print("Courses Taught:");
		if(courses.isEmpty()) {
			System.out.println("None");
		}else {
			for(Course c : courses) {
				System.out.print(c.getCourseName()+ "|");
			}
			System.out.println();
		}
		System.out.println("----------------------------");
	}

}
