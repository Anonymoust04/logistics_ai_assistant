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

import com.example.logistics_ai_assistant.entities.Parcel;
import com.example.logistics_ai_assistant.enums.ServiceType;

@RestController
@RequestMapping("/api/parcel")
public class ParcelController {
    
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

    private static Parcel rowMapper(ResultSet rs, int rowId) throws SQLException {

        return new Parcel(
                UUID.fromString(rs.getString("parcel_serial_id")),
                UUID.fromString(rs.getString("sender_client_id")),
                UUID.fromString(rs.getString("receiver_client_id")),
                rs.getFloat("weight_kg"),
                rs.getBoolean("fragile"),
                rs.getString("contents_description"),
                rs.getString("declared_value"),
                ServiceType.convertFromStr(rs.getString("service_type"))
            );
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Parcel> getAll() {

        String sql = "SELECT * FROM PARCEL";

        return jdbcTemplate.query(
            sql,
            ParcelController::rowMapper
        );
    }

}
