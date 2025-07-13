package com.eazyByte.springBootSecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    @GetMapping("/welcome")
public String welcome() {
    return "welcome to srping without seciurity";
    }
}
