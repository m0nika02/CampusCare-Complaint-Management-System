
package com.campuscare.service;


import com.campuscare.dao.ComplaintDAO;
import com.campuscare.model.Complaint;
import com.campuscare.model.ComplaintRemark;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintDAO complaintDAO;

    public ComplaintService(ComplaintDAO complaintDAO) {
        this.complaintDAO = complaintDAO;
    }

    // Submit a new complaint
    public boolean submitComplaint(Complaint complaint) {

        int result = complaintDAO.saveComplaint(complaint);

        return result > 0;
    }

    // Get complaints of a particular student
    public List<Complaint> getStudentComplaints(int studentId) {

        return complaintDAO.getComplaintsByStudentId(studentId);
    }

// Get all complaints for admin
public List<Complaint> getAllComplaints() {
    return complaintDAO.getAllComplaints();
}

// Update complaint status
public boolean updateComplaintStatus(int complaintId, String status) {

    int result = complaintDAO.updateComplaintStatus(complaintId, status);

    return result > 0;
}

// Save admin remark
public boolean saveRemark(ComplaintRemark complaintRemark) {

    int result = complaintDAO.saveRemark(complaintRemark);

    return result > 0;
}

// Get remarks for a particular complaint
public List<ComplaintRemark> getRemarksByComplaintId(int complaintId) {

    return complaintDAO.getRemarksByComplaintId(complaintId);
}

// Update an existing admin remark
public boolean updateRemark(int remarkId, String remark) {

    int result = complaintDAO.updateRemark(remarkId, remark);

    return result > 0;
}

// Delete an admin remark
public boolean deleteRemark(int remarkId) {

    int result = complaintDAO.deleteRemark(remarkId);

    return result > 0;
}


    // Get total number of complaints
    public int getTotalComplaints() {
        return complaintDAO.getTotalComplaints();
    }

    // Get number of pending complaints
    public int getPendingComplaints() {
        return complaintDAO.getPendingComplaints();
    }

    // Get number of complaints in progress
    public int getInProgressComplaints() {
        return complaintDAO.getInProgressComplaints();
    }

    // Get number of resolved complaints
    public int getResolvedComplaints() {
        return complaintDAO.getResolvedComplaints();
    }


}
