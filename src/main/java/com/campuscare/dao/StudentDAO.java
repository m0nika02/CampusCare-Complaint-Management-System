

package com.campuscare.dao;
import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

import com.campuscare.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAO {

    private final JdbcTemplate jdbcTemplate;

    public StudentDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Check whether email already exists
    public boolean emailExists(String email) {

        String sql = "SELECT COUNT(*) FROM students WHERE email = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, email);

        return count != null && count > 0;
    }

    // Save student details in database
    public int saveStudent(Student student) {

        String sql = "INSERT INTO students "
                + "(name, email, password, department) "
                + "VALUES (?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getPassword(),
                student.getDepartment()
        );
    }
    public Student findByEmail(String email) {
    String sql = "SELECT * FROM students WHERE email = ?";

    List<Student> students = jdbcTemplate.query(
            sql,
            new BeanPropertyRowMapper<>(Student.class),
            email
    );

    return students.isEmpty() ? null : students.get(0);
}
}
