package com.zen.sbean;

public class Employee {
	Integer eID;
	String eName;
	double salary;
	String Department;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(Integer eID, String eName, double salary, String department) {
		super();
		this.eID = eID;
		this.eName = eName;
		this.salary = salary;
		Department = department;
	}
	public Integer geteID() {
		return eID;
	}
	public void seteID(Integer eID) {
		this.eID = eID;
	}
	public String geteName() {
		return eName;
	}
	public void seteName(String eName) {
		this.eName = eName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	@Override
	public String toString() {
		return "Employee [eID=" + eID + ", eName=" + eName + ", salary=" + salary + ", Department=" + Department + "]";
	}
	

}
