package com.fif.datalayer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.config.DatabaseCustomerRow;
import com.fif.datalayer.config.DatabaseSchemaStatus;
import com.fif.datalayer.config.DatatabaseStatus;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class Root {
    private final JdbcTemplate jdbcTemplate;

    @Value("${spring.flyway.default-schema:public}")
    private String databaseSchema;

    @GetMapping
    public String hello() {
        return "API RUNNING".toUpperCase();
    }

    @GetMapping("/database")
    public DatatabaseStatus testConnectionDb() {
        String databaseName = jdbcTemplate.queryForObject("SELECT CURRENT_DATABASE()", String.class);

        return DatatabaseStatus.builder()
                .status(true)
                .message("PostgreSql Online")
                .databaseName(databaseName)
                .build();
    }

    @GetMapping("/database/schema")
    public DatabaseSchemaStatus getDatabaseSchema() {
        List<String> tables = jdbcTemplate.queryForList("""
                SELECT table_name
                FROM information_schema.tables
                WHERE table_schema = ?
                ORDER BY table_name
                """, String.class, databaseSchema);

        return DatabaseSchemaStatus.builder().schemaName(databaseSchema)
                .tables(tables)
                .message("Flyaway Migration Has Prepared the Database Schema")
                .build();
    }

    @GetMapping("/api/database/customers")
    public List<DatabaseCustomerRow> getDataCustomers() {
        return jdbcTemplate.query("""
                SELECT ID, FULL_NAME, PHONE_NUMBER, EMAIL
                FROM CUSTOMERS
                ORDER BY ID
                """,
                (rs, rowNum) -> DatabaseCustomerRow.builder()
                        .id(rs.getLong("id"))
                        .fullName(rs.getString("full_name"))
                        .phoneNumber(rs.getString("phone_number"))
                        .email(rs.getString("email"))
                        .build());
    }

}
