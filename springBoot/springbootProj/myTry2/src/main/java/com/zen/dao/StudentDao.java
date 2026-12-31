package com.zen.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.zen.sbeans.Student;

@Repository 
public class StudentDao {

    private final JdbcTemplate jdbcTemplate;

    // Constructor injection
    public StudentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // INSERT
    public int saveStudent(Student student) {

        String sql =
            "INSERT INTO student (id, name, city) VALUES (?, ?, ?)";

       return jdbcTemplate.update(
        		sql,
        		student.getId(),
        		student.getName(),
        		student.getCity());
        
    }

    // UPDATE
    public int updateStudent(Student student) {

        String sql =
            "UPDATE student SET name = ?, city = ? WHERE id = ?";

        return jdbcTemplate.update(
            sql,
            student.getName(),
            student.getCity(),
            student.getId()
        );
    }

    // DELETE
    public int deleteStudent(int id) {

        String sql = "DELETE FROM student WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }

    // SELECT ONE STUDENT
    public Student getStudentById(int id) {

        String sql =
            "SELECT id, name, city FROM student WHERE id = ?";

        return jdbcTemplate.queryForObject(
            sql,
            (rs, rowNum) -> new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("city")
            ),
            id
        );
    }

    // SELECT ALL STUDENTS
    public List<Student> getAllStudents() {

        String sql =
            "SELECT id, name, city FROM student ORDER BY id";

        return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("city")
            )
        );
    }

}


