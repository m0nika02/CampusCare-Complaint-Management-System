
package com.campuscare.model;

import java.util.List;
import java.sql.Timestamp;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Complaint {

   private int complaintId;
private int studentId;

@NotBlank(message = "Complaint title is required.")
@Size(min = 5, max = 100, message = "Title must be between 5 and 100 characters.")
private String title;

@NotBlank(message = "Please select a complaint category.")
private String category;

@NotBlank(message = "Complaint description is required.")
@Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters.")
private String description;

@NotBlank(message = "Please select a complaint priority.")
private String priority;

private String status;
private Timestamp createdAt;
private List<ComplaintRemark> remarks;
    public Complaint() {
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public List<ComplaintRemark> getRemarks() {
    return remarks;
}

public void setRemarks(List<ComplaintRemark> remarks) {
    this.remarks = remarks;
}

}
