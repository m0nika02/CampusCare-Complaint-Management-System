
package com.campuscare.controller;


import com.campuscare.model.Complaint;
import com.campuscare.model.ComplaintRemark;
import com.campuscare.service.ComplaintService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@Controller
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // Display complaint submission form
    @GetMapping("/student/complaints/new")
    public String showComplaintForm(HttpSession session, Model model) {

        Integer studentId = (Integer) session.getAttribute("studentId");

        if (studentId == null) {
            return "redirect:/login";
        }

        model.addAttribute("complaint", new Complaint());

        return "submit-complaint";
    }

    // Submit a new complaint
@PostMapping("/student/complaints/new")
public String submitComplaint(
        @Valid @ModelAttribute("complaint") Complaint complaint,
        BindingResult bindingResult,
        HttpSession session,
        Model model) {

    Integer studentId = (Integer) session.getAttribute("studentId");

    if (studentId == null) {
        return "redirect:/login";
    }

    complaint.setStudentId(studentId);

    // Check validation errors
    if (bindingResult.hasErrors()) {
        model.addAttribute("message",
                "Please correct the errors in your complaint form.");
        return "submit-complaint";
    }

// Allow only valid priority values
if (!"Low".equals(complaint.getPriority())
        && !"Medium".equals(complaint.getPriority())
        && !"High".equals(complaint.getPriority())) {

    model.addAttribute("message",
            "Invalid priority selected. Please choose Low, Medium or High.");

    return "submit-complaint";
}

    boolean success = complaintService.submitComplaint(complaint);

    if (success) {
        return "redirect:/student/complaints";
    }

    model.addAttribute("message",
            "Unable to submit complaint. Please try again.");

    return "submit-complaint";
}

    // Display complaints submitted by the logged-in student
    @GetMapping("/student/complaints")
public String viewMyComplaints(HttpSession session, Model model) {

    Integer studentId = (Integer) session.getAttribute("studentId");

    if (studentId == null) {
        return "redirect:/login";
    }

    List<Complaint> complaints =
            complaintService.getStudentComplaints(studentId);

    // Retrieve admin remarks for each complaint
    for (Complaint complaint : complaints) {

        List<ComplaintRemark> remarks =
                complaintService.getRemarksByComplaintId(
                        complaint.getComplaintId());

        complaint.setRemarks(remarks);
    }

    model.addAttribute("complaints", complaints);

    return "my-complaints";
}

}
