package toto;

import java.util.ArrayList;
import java.util.List;

public class University {
	private String universityName;
	private List<Professor>professors;
	
	public University(String universityName) {
		this.universityName = universityName;
		this.professors = new ArrayList<>();
	}
	
	public void addProfessor(Professor prof) {
		professors.add(prof);
	}
	
	public void showUniversityDetails() {
		System.out.println("University:"+universityName);
		System.out.println("Professors:");
		for(Professor p : professors) {
			p.showProfessorDetails();
		}
	}
	

}
