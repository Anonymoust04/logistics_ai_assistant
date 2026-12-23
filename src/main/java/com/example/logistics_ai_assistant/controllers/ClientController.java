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

import com.example.logistics_ai_assistant.entities.Client;
import com.example.logistics_ai_assistant.enums.ClientType;


@RestController
@RequestMapping("/api/client")
public class ClientController {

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

    private static Client rowMapper(ResultSet rs, int rowId) throws SQLException {

        return new Client(
                UUID.fromString(rs.getString("client_id")),
                ClientType.convertFromStr(rs.getString("client_type")),
                rs.getString("name"),
                rs.getString("contact_name"),
                rs.getString("email"),
                rs.getString("phone"),
                UUID.fromString(rs.getString("address_id"))
            );
    }

    // @ResponseStatus(HttpStatus.OK)
    @GetMapping("/get_all")
    public List<Client> getAll() {

        String sql = "SELECT * FROM CLIENT";

        return jdbcTemplate.query(
            sql,
            ClientController::rowMapper
        );
    }
    
}
