
package com.campuscare.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.campuscare.model.Complaint;
import java.util.List;
import com.campuscare.model.ComplaintRemark;
import com.campuscare.service.ComplaintService;
import com.campuscare.model.Admin;
import com.campuscare.service.AdminService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AdminController {

    private final AdminService adminService;

    private final ComplaintService complaintService;

    public AdminController(AdminService adminService,
                           ComplaintService complaintService) {

        this.adminService = adminService;
        this.complaintService = complaintService;
    }

    // Display admin login page
    @GetMapping("/admin/login")
    public String showAdminLogin() {
        return "admin-login";
    }

    // Process admin login
    @PostMapping("/admin/login")
public String loginAdmin(
        @RequestParam String username,
        @RequestParam String password,
        HttpSession session,
        HttpServletRequest request,
        Model model) {

    Admin admin = adminService.loginAdmin(username, password);

    if (admin != null) {

        request.changeSessionId();

        session.setAttribute("adminId", admin.getAdminId());
        session.setAttribute("adminUsername", admin.getUsername());

        return "redirect:/admin/dashboard";
    }

    model.addAttribute("message", "Invalid username or password!");
    return "admin-login";
}
    
// Display admin dashboard with all complaints
// Display admin dashboard with all complaints and their remarks
@GetMapping("/admin/dashboard")
public String adminDashboard(HttpSession session, Model model) {

    Integer adminId = (Integer) session.getAttribute("adminId");

    if (adminId == null) {
        return "redirect:/admin/login";
    }

    String adminUsername = (String) session.getAttribute("adminUsername");

    model.addAttribute("adminUsername", adminUsername);

// Dashboard statistics
model.addAttribute("totalComplaints",
        complaintService.getTotalComplaints());

model.addAttribute("pendingComplaints",
        complaintService.getPendingComplaints());

model.addAttribute("inProgressComplaints",
        complaintService.getInProgressComplaints());

model.addAttribute("resolvedComplaints",
        complaintService.getResolvedComplaints());

    List<Complaint> complaints = complaintService.getAllComplaints();

    // Retrieve remarks for each complaint
    for (Complaint complaint : complaints) {

        List<ComplaintRemark> remarks =
                complaintService.getRemarksByComplaintId(
                        complaint.getComplaintId());

        complaint.setRemarks(remarks);
    }

    model.addAttribute("complaints", complaints);

    return "admin-dashboard";
}

// Update complaint status
@PostMapping("/admin/complaints/update-status")
public String updateComplaintStatus(
        @RequestParam int complaintId,
        @RequestParam String status,
        HttpSession session) {

    Integer adminId = (Integer) session.getAttribute("adminId");

    if (adminId == null) {
        return "redirect:/admin/login";
    }

    // Allow only valid complaint statuses
    if (!status.equals("Pending")
            && !status.equals("In Progress")
            && !status.equals("Resolved")) {

        return "redirect:/admin/dashboard";
    }

    complaintService.updateComplaintStatus(complaintId, status);

    return "redirect:/admin/dashboard";
}

// Add remark to a complaint
@PostMapping("/admin/complaints/add-remark")
public String addRemark(
        @Valid @ModelAttribute("complaintRemark") ComplaintRemark complaintRemark,
        BindingResult bindingResult,
        HttpSession session) {

    Integer adminId = (Integer) session.getAttribute("adminId");

    if (adminId == null) {
        return "redirect:/admin/login";
    }

    if (bindingResult.hasErrors()) {
        return "redirect:/admin/dashboard";
    }

    complaintRemark.setAdminId(adminId);

    complaintService.saveRemark(complaintRemark);

    return "redirect:/admin/dashboard";
}

// Edit an existing admin remark
@PostMapping("/admin/complaints/edit-remark")
public String editRemark(
        @Valid @ModelAttribute("complaintRemark") ComplaintRemark complaintRemark,
        BindingResult bindingResult,
        HttpSession session) {

    Integer adminId = (Integer) session.getAttribute("adminId");

    if (adminId == null) {
        return "redirect:/admin/login";
    }

    if (bindingResult.hasErrors()) {
        return "redirect:/admin/dashboard";
    }

    complaintService.updateRemark(
            complaintRemark.getRemarkId(),
            complaintRemark.getRemark());

    return "redirect:/admin/dashboard";
}

// Delete an admin remark
@PostMapping("/admin/complaints/delete-remark")
public String deleteRemark(
        @RequestParam int remarkId,
        HttpSession session) {

    Integer adminId = (Integer) session.getAttribute("adminId");

    if (adminId == null) {
        return "redirect:/admin/login";
    }

    complaintService.deleteRemark(remarkId);

    return "redirect:/admin/dashboard";
}

// Admin logout
    @GetMapping("/admin/logout")
    public String logoutAdmin(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }


}
