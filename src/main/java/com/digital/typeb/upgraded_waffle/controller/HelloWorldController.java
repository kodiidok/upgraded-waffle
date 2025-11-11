package com.digital.typeb.upgraded_waffle.controller;

import org.springframework.boot.SpringApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.digital.typeb.upgraded_waffle.service.HelloWorldService;

@RestController
public class HelloWorldController {
    public static void main(String[] args) {
        SpringApplication.run(HelloWorldController.class, args);
    }

    @GetMapping("/hello-world")
    public ResponseEntity<Object> helloWorld(
            @RequestParam(value = "name", required = false) String name) {

        // Delegate to the service class
        return new HelloWorldService().greeting(name);
    }
}