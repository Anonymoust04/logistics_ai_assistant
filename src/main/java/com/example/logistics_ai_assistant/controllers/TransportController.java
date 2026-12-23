package com.example.logistics_ai_assistant.controllers;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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

import com.example.logistics_ai_assistant.entities.Transport;
import com.example.logistics_ai_assistant.enums.TransportType;

@RestController
@RequestMapping("/api/transport")
public class TransportController {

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

    private static Transport rowMapper(ResultSet rs, int rowId) throws SQLException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return new Transport(
            UUID.fromString(rs.getString("transport_id")),
            TransportType.convertFromStr(rs.getString("transport_type")),
            rs.getString("registration_number"),
            LocalDate.parse(rs.getString("registration_date"), formatter),
            rs.getString("last_maintenance_date") != null ? LocalDate.parse(rs.getString("last_maintenance_date"), formatter) : null
        );
            
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Transport> getAll() {

        String sql = "SELECT * FROM TRANSPORT";

        return jdbcTemplate.query(
            sql,
            TransportController::rowMapper
        );
    }
    
}
