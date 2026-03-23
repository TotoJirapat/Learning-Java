package toto;

public class Student extends Person {
	private String stu_id;
	private String major;
	private static int count;
	
	public Student() {
		count++;
	}

	public String getStu_id() {
		return stu_id;
	}

	public void setStu_id(String stu_id) {
		this.stu_id = stu_id;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}
	
	public String toString() {
		return "Student:"+count+"\n"+stu_id+"\n"+name+"\n"+major;
	}

}
