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

import com.example.logistics_ai_assistant.entities.TrackingEvent;
import com.example.logistics_ai_assistant.enums.DelayReason;
import com.example.logistics_ai_assistant.enums.EventType;


@RestController
@RequestMapping("/api/tracking_event")
public class TrackingEventController {
    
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

    private static TrackingEvent rowMapper(ResultSet rs, int rowId) throws SQLException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return new TrackingEvent(
                UUID.fromString(rs.getString("event_id")),
                UUID.fromString(rs.getString("parcel_serial_id")),
                rs.getString("delivery_id") != null ? UUID.fromString(rs.getString("delivery_id")) : null,
                rs.getString("hub_id") != null ? UUID.fromString(rs.getString("hub_id")) : null,
                EventType.convertFromStr(rs.getString("event_type")),
                LocalDateTime.parse(rs.getString("event_timestamp"), formatter),
                rs.getString("delay_reason") != null ? DelayReason.convertFromStr(rs.getString("delay_reason")) : null
            );
            
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<TrackingEvent> getAll() {

        String sql = "SELECT * FROM TRACKING_EVENT";

        return jdbcTemplate.query(
            sql,
            TrackingEventController::rowMapper
        );
    }

}
