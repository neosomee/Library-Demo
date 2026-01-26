package com.example.web.demoo.controllers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
    @GetMapping
    public String testAPI() {
        return "HEllo, WEB APP IS WORKING";
    }
}
