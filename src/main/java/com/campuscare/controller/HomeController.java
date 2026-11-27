
package com.campuscare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("projectName", "CampusCare");
        model.addAttribute("message",
                "College Complaint and Grievance Management System");

        return "home";
    }
}
