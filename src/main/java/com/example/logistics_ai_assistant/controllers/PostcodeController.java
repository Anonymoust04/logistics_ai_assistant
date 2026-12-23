package com.example.logistics_ai_assistant.controllers;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics_ai_assistant.entities.Postcode;

@RestController
@RequestMapping("/api/postcode")
public class PostcodeController {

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

    private static Postcode rowMapper(ResultSet rs, int rowId) throws SQLException {

        return new Postcode(
                rs.getString("postcode"),
                rs.getString("country_code"),
                rs.getString("area"),
                rs.getString("city"),
                rs.getString("district"),
                rs.getString("state")
            );
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Postcode> getAll() {

        String sql = "SELECT * FROM POSTCODE";

        return jdbcTemplate.query(
            sql,
            PostcodeController::rowMapper
        );
    }
    
}
