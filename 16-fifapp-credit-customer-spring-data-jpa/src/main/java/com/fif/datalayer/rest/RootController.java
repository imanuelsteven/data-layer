package com.fif.datalayer.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class RootController {

    @GetMapping
    public String hello() {
        return "API RUNNING".toUpperCase();
    }

}
