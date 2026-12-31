package com.zen.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.zen.sbean.Employee;

@Repository
public class EmpCrudOperation {
	@Autowired
	JdbcTemplate jt;
	@Autowired
	EmpRowMapper rowMapper;

	public String addEmp(Employee emp) {
		String sql = "INSERT INTO EMPLOYEE VALUES(?,?,?,?)";
		int count = jt.update(sql, emp.geteID(), emp.geteName(), emp.getSalary(), emp.getDepartment());
		return (count > 0) ? "Employee added Succesfully" : "Employee not added";
	}

	public String addALL(ArrayList<Employee> emp1) {
		String sql = "INSERT INTO EMPLOYEE VALUES(?,?,?,?)";
		int count = 0;
		for (Employee emp : emp1) {
			count = jt.update(sql, emp.geteID(), emp.geteName(), emp.getSalary(), emp.getDepartment());
		}
		return (count > 0) ? "Employee added Succesfully" : "Employee not added";
	}
	public String updateEmp(String Dept, Integer id) {
		String update = "UPDATE EMPLOYEE SET DEPARTMENT=? WHERE EID=?";
		int count = jt.update(update, Dept, id);
		return (count > 0) ? "Employee Updated Succesfully" : "Employee not FOUND";
	}

	public String removeEmp(Integer id) {
		String sql = "DELETE EMPLOYEE WHERE EID=?";
		int count = jt.update(sql, id);
		return (count > 0) ? "Employee DELETE Succesfully" : "Employee not FOUND";
	}
	
	public ArrayList<Employee> viewAllEmp(){
		String sql = "SELECT * FROM EMPLOYEE";
		return (ArrayList<Employee>) jt.query(sql, rowMapper);
		
	}
	public Employee getById(int id) {
		String sql = "SELECT * FROM EMPLOYEE WHERE EID=?";
		return jt.queryForObject(
		sql,(rs,rn)->{
			Employee em=new Employee();
			em.seteID(rs.getInt("EID"));
			em.seteName(rs.getString("ENAME"));
			em.setSalary(rs.getDouble("SALARY"));
			em.setDepartment(rs.getString("DEPARTMENT"));
			return em;
		} ,id); 
				
				
	}

}
