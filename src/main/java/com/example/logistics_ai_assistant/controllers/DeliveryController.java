package com.example.logistics_ai_assistant.controllers;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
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

import com.example.logistics_ai_assistant.entities.Delivery;
import com.example.logistics_ai_assistant.enums.DeliveryStatus;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {
    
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

    private static Delivery rowMapper(ResultSet rs, int rowId) throws SQLException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return new Delivery(
                UUID.fromString(rs.getString("delivery_id")),
                UUID.fromString(rs.getString("parcel_serial_id")),
                rs.getInt("leg_number"),
                UUID.fromString(rs.getString("transport_id")),
                rs.getString("driver_staff_id") != null ? UUID.fromString(rs.getString("driver_staff_id")) : null,
                DeliveryStatus.convertFromStr(rs.getString("status")),
                UUID.fromString(rs.getString("origin_address_id")),
                UUID.fromString(rs.getString("destination_address_id")),
                LocalDateTime.parse(rs.getString("departure_time"), formatter),
                LocalDateTime.parse(rs.getString("expected_arrival_time"), formatter),
                rs.getString("actual_arrival_time") != null ? LocalDateTime.parse(rs.getString("actual_arrival_time"), formatter) : null
            );
            
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Delivery> getAll() {

        String sql = "SELECT * FROM DELIVERY";

        return jdbcTemplate.query(
            sql,
            DeliveryController::rowMapper
        );
    }

}
