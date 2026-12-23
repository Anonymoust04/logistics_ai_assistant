package com.example.logistics_ai_assistant.controllers;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics_ai_assistant.entities.Staff;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    JdbcTemplate jdbcTemplate;

    @Autowired
    public void setTemplate(DataSource dataSource){
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/test")
    public String testString() {
        return "Hello World";
    }

    private static Staff rowMapper(ResultSet rs, int rowId) throws SQLException {

        return new Staff(
                UUID.fromString(rs.getString("staff_id")),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone"),
                UUID.fromString(rs.getString("hub_id")),
                rs.getString("role")
            );
            
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Staff> getAll() {

        String sql = "SELECT * FROM STAFF";

        return jdbcTemplate.query(
            sql,
            StaffController::rowMapper
        );
    }
    
}
