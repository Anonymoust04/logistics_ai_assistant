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

import com.example.logistics_ai_assistant.entities.Address;

@RestController
@RequestMapping("/api/address")
public class AddressController {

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

    private static Address rowMapper(ResultSet rs, int rowId) throws SQLException {

        // System.out.println(rs.getString("address_id"));

        return new Address(
                UUID.fromString(rs.getString("address_id")),
                rs.getString("address_type"),
                rs.getString("unit"),
                rs.getString("building"),
                rs.getInt("street_number"),
                rs.getString("street"),
                rs.getString("postcode"),
                rs.getString("country_code"),
                rs.getFloat("latitude"),
                rs.getFloat("longitude")
            );
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Address> getAllAddresses() {

        String sql = "SELECT * FROM ADDRESS";

        return jdbcTemplate.query(
            sql,
            AddressController::rowMapper
        );
    }

}