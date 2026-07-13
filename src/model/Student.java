package model;

public class Student {
	private int studentId ;
	private String studentName;
	private String studentEmail;
	private String studentCourse;
	
	public Student() {
		
	}

	public Student(int studentId, String studentName, String studentEmail, String studentCouurce) {
		
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentEmail = studentEmail;
		this.studentCourse = studentCouurce;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStudentEmail() {
		return studentEmail;
	}

	public void setStudentEmail(String studentEmail) {
		this.studentEmail = studentEmail;
	}

	public String getStudentCourse() {
		return studentCourse;
	}

	public void setStudentCourse(String studentCourse) {
		this.studentCourse = studentCourse;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId 
				+ ", studentName=" + studentName 
				+ ", studentEmail=" + studentEmail
				+ ", studentCourse=" + studentCourse + "]";
	}
	
	
	
}
