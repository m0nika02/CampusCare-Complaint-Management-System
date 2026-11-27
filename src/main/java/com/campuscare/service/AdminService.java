
package com.campuscare.service;

import com.campuscare.dao.AdminDAO;
import com.campuscare.model.Admin;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AdminService {

    private final AdminDAO adminDAO;
    private final BCryptPasswordEncoder passwordEncoder;

    public AdminService(AdminDAO adminDAO) {
        this.adminDAO = adminDAO;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Admin loginAdmin(String username, String password) {

        Admin admin = adminDAO.findByUsername(username);

        if (admin == null) {
            return null;
        }

        boolean passwordMatches = passwordEncoder.matches(
                password, admin.getPassword());

        if (passwordMatches) {
            return admin;
        }

        return null;
    }
}
