
package com.campuscare.service;

import com.campuscare.dao.StudentDAO;
import com.campuscare.model.Student;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class StudentService {

    private final StudentDAO studentDAO;
    private final BCryptPasswordEncoder passwordEncoder;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // Register a new student
    public String registerStudent(Student student) {

        // Check if email already exists
        if (studentDAO.emailExists(student.getEmail())) {
            return "Email already registered!";
        }

        // Hash the password
        String encodedPassword =
                passwordEncoder.encode(student.getPassword());

        student.setPassword(encodedPassword);

        // Save student in database
        int result = studentDAO.saveStudent(student);

        if (result > 0) {
            return "Registration successful!";
        } else {
            return "Registration failed!";
        }
    }
    public Student loginStudent(String email, String password) {

    Student student = studentDAO.findByEmail(email);

    if (student == null) {
        return null;
    }

    boolean passwordMatches = passwordEncoder.matches(
            password,
            student.getPassword()
    );

    if (passwordMatches) {
        return student;
    }

    return null;
}

}
