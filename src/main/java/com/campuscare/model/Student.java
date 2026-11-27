
package com.campuscare.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Student {

    private int studentId;

@NotBlank(message = "Name is required.")
@Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters.")
private String name;

@NotBlank(message = "Email is required.")
@Email(message = "Please enter a valid email address.")
private String email;

@NotBlank(message = "Password is required.")
@Size(min = 8, message = "Password must contain at least 8 characters.")
private String password;

@NotBlank(message = "Department is required.")
private String department;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String name, String email,
                   String password, String department) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.department = department;
    }

    // Getters and Setters

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
