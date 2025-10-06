package com.healthcare.analytics.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Chetanand Meher
 */
@RestController
public class Hello {
    @GetMapping("/hello")
    public String sayHello() {
        return "Healthcare Analytics API is running 🚀";
    }
}
