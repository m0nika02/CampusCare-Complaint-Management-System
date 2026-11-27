
package com.campuscare.dao;

import com.campuscare.model.ComplaintRemark;
import com.campuscare.model.Complaint;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ComplaintDAO {

    private final JdbcTemplate jdbcTemplate;

    public ComplaintDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Save a new complaint
    public int saveComplaint(Complaint complaint) {

        String sql = "INSERT INTO complaints "
                + "(student_id, title, category, description, priority) "
                + "VALUES (?, ?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                complaint.getStudentId(),
                complaint.getTitle(),
                complaint.getCategory(),
                complaint.getDescription(),
                complaint.getPriority()
        );
    }

    // Get all complaints submitted by a particular student
    public List<Complaint> getComplaintsByStudentId(int studentId) {

        String sql = "SELECT * FROM complaints "
                + "WHERE student_id = ? ORDER BY created_at DESC";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Complaint.class),
                studentId
        );
    }

    // Get all complaints submitted by students
public List<Complaint> getAllComplaints() {

    String sql = "SELECT * FROM complaints ORDER BY created_at DESC";

    return jdbcTemplate.query(
            sql,
            new BeanPropertyRowMapper<>(Complaint.class)
    );
}

// Update complaint status
public int updateComplaintStatus(int complaintId, String status) {

    String sql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";

    return jdbcTemplate.update(sql, status, complaintId);
}

// Save admin remark for a complaint
public int saveRemark(ComplaintRemark complaintRemark) {

    String sql = "INSERT INTO complaint_remarks "
            + "(complaint_id, admin_id, remark) "
            + "VALUES (?, ?, ?)";

    return jdbcTemplate.update(
            sql,
            complaintRemark.getComplaintId(),
            complaintRemark.getAdminId(),
            complaintRemark.getRemark()
    );
}

// Get remarks for a particular complaint
public List<ComplaintRemark> getRemarksByComplaintId(int complaintId) {

    String sql = "SELECT * FROM complaint_remarks "
            + "WHERE complaint_id = ? ORDER BY created_at DESC";

    return jdbcTemplate.query(
            sql,
            new BeanPropertyRowMapper<>(ComplaintRemark.class),
            complaintId
    );
}

// Update an existing admin remark
public int updateRemark(int remarkId, String remark) {

    String sql = "UPDATE complaint_remarks "
            + "SET remark = ? WHERE remark_id = ?";

    return jdbcTemplate.update(sql, remark, remarkId);
}

// Delete an admin remark
public int deleteRemark(int remarkId) {

    String sql = "DELETE FROM complaint_remarks "
            + "WHERE remark_id = ?";

    return jdbcTemplate.update(sql, remarkId);
}


// Get total number of complaints
public int getTotalComplaints() {

    String sql = "SELECT COUNT(*) FROM complaints";

    return jdbcTemplate.queryForObject(sql, Integer.class);
}

// Get number of pending complaints
public int getPendingComplaints() {

    String sql = "SELECT COUNT(*) FROM complaints WHERE status = ?";

    return jdbcTemplate.queryForObject(sql, Integer.class, "Pending");
}

// Get number of complaints in progress
public int getInProgressComplaints() {

    String sql = "SELECT COUNT(*) FROM complaints WHERE status = ?";

    return jdbcTemplate.queryForObject(sql, Integer.class, "In Progress");
}

// Get number of resolved complaints
public int getResolvedComplaints() {

    String sql = "SELECT COUNT(*) FROM complaints WHERE status = ?";

    return jdbcTemplate.queryForObject(sql, Integer.class, "Resolved");
}


}
