package toto;

public class Course {
	private String courseName;
	private String courseCode;
	
	public Course(String courseName,String courseCode) {
		this.courseName = courseName;
		this.courseCode = courseCode;
	}
	
	public String getCourseName() {
		return courseName;
	}
	
	public String courseCode() {
		return courseCode;
	}
	
	public void showCourseDetails() {
		System.out.println("Courses Taught: "+courseName+"+courseCode");
	}
}
