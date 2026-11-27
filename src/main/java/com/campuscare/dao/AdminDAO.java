
package com.campuscare.dao;

import com.campuscare.model.Admin;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdminDAO {

    private final JdbcTemplate jdbcTemplate;

    public AdminDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Find admin using username
    public Admin findByUsername(String username) {

        String sql = "SELECT * FROM admins WHERE username = ?";

        List<Admin> admins = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Admin.class),
                username
        );

        return admins.isEmpty() ? null : admins.get(0);
    }
}
