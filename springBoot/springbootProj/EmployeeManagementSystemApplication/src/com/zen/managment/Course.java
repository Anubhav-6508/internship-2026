package com.zen.managment;

public class Course {
	int courseld;
	String courseName;
	double courseFee;
	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Course(int courseld, String courseName, double courseFee) {
		super();
		this.courseld = courseld;
		this.courseName = courseName;
		this.courseFee = courseFee;
	}
	public int getCourseld() {
		return courseld;
	}
	public void setCourseld(int courseld) {
		this.courseld = courseld;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public double getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(double courseFee) {
		this.courseFee = courseFee;
	}
	@Override
	public String toString() {
		return "Course [courseld=" + courseld + ", courseName=" + courseName + ", courseFee=" + courseFee + "]";
	}

	
}
