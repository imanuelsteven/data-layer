package com.fif.datalayer.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.dto.DatatabaseStatus;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class Root {
    private final JdbcTemplate jdbcTemplate;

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

}
