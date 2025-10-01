package com.example.hello_world_spring_boot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/mySpringBootProject")
public class HelloController {

    @GetMapping("/getHello")
    public String getHello(){
        return "Hello World Spring Boot";
    }
}
