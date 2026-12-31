package com.zen.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.zen.sbean.Employee;

@Component
public class EmpRowMapper implements RowMapper<Employee> {

	@Override
	public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method s
		Employee em=new Employee();
		em.seteID(rs.getInt("EID"));
		em.seteName(rs.getString("ENAME"));
		em.setSalary(rs.getDouble("SALARY"));
		em.setDepartment(rs.getString("DEPARTMENT"));
		return em;
	}

}
