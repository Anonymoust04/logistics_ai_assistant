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

import com.example.logistics_ai_assistant.entities.Hub;
import com.example.logistics_ai_assistant.enums.HubType;

@RestController
@RequestMapping("/api/hub")
public class HubController {
    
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

    private static Hub rowMapper(ResultSet rs, int rowId) throws SQLException {

        return new Hub(
                UUID.fromString(rs.getString("hub_id")),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone"),
                HubType.convertFromStr(rs.getString("hub_type")),
                UUID.fromString(rs.getString("address_id")),
                rs.getString("unlocode")
            );
            
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Hub> getAll() {

        String sql = "SELECT * FROM HUB";

        return jdbcTemplate.query(
            sql,
            HubController::rowMapper
        );
    }

}
