package com.zen.managment;

public class Student {
	int studentld;
	String studentName;
	String studentEmail;
	int courseId;
	
	public Student(int studentld, String studentName, String studentEmail, int courseId) {
		super();
		this.studentld = studentld;
		this.studentName = studentName;
		this.studentEmail = studentEmail;
		this.courseId = courseId;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getStudentld() {
		return studentld;
	}
	public void setStudentld(int studentld) {
		this.studentld = studentld;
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
	
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	@Override
	public String toString() {
		return "Student [studentld=" + studentld + ", studentName=" + studentName + ", studentEmail=" + studentEmail
				+ ", courseId=" + courseId + "]";
	}
	


}
