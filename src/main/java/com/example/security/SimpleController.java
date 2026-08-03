package com.example.security;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello Guys welcome to Introduction of security";
    }

    @GetMapping("/contact")
    public String contact(){
        return "Hello Guys welcome to Introduction of security";
    }
}
