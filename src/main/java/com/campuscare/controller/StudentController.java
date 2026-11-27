

package com.campuscare.controller;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import com.campuscare.model.Student;
import com.campuscare.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Display registration page
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {

        model.addAttribute("student", new Student());

        return "register";
    }

    // Process registration form
    @PostMapping("/register")
public String registerStudent(
        @Valid @ModelAttribute("student") Student student,
        BindingResult bindingResult,
        Model model) {

    if (bindingResult.hasErrors()) {
        model.addAttribute("message", "Please correct the errors in the registration form.");
        return "register";
    }

    String message = studentService.registerStudent(student);

    model.addAttribute("message", message);

    if (message.equals("Registration successful!")) {
        model.addAttribute("student", new Student());
    }

    return "register";
}

    @GetMapping("/login")
public String showLoginForm() {
    return "login";
}

@PostMapping("/login")
public String loginStudent(
        @RequestParam String email,
        @RequestParam String password,
        HttpSession session,
        HttpServletRequest request,
        Model model) {

    Student student = studentService.loginStudent(email, password);

    if (student != null) {

        request.changeSessionId();

        session.setAttribute("studentId", student.getStudentId());
        session.setAttribute("studentName", student.getName());

        return "redirect:/student/dashboard";
    }

    model.addAttribute("message", "Invalid email or password!");
    return "login";
}

@GetMapping("/student/dashboard")
public String studentDashboard(HttpSession session, Model model) {

    Integer studentId = (Integer) session.getAttribute("studentId");

    if (studentId == null) {
        return "redirect:/login";
    }

    String studentName = (String) session.getAttribute("studentName");

    model.addAttribute("studentName", studentName);

    return "student-dashboard";
}

@GetMapping("/logout")
public String logoutStudent(HttpSession session) {

    session.invalidate();

    return "redirect:/login";
}

}
