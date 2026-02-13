package com.RestfulAPI.RestWebAssignment.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to spring boot";
    }
}
