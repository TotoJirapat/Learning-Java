package toto;

public class Teacher extends Person {
	private String acad_pso;
	private String degree;
	
	public String getAcad_pso() {
		return acad_pso;
	}
	public void setAcad_pso(String acad_pso) {
		this.acad_pso = acad_pso;
	}
	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	@Override
	public String toString() {
		return "Teacher [name=" + name + ", acad_pso=" + acad_pso + ", degree=" + degree + "]";
	}
	
	

}
