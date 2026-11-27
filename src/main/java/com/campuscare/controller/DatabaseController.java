
package com.campuscare.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseController {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/test-db")
    public String testDatabase() {

        String databaseName = jdbcTemplate.queryForObject(
                "SELECT DATABASE()", String.class);

        return "Database connected successfully! Connected database: "
                + databaseName;
    }
}
