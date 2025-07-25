package com.eazyByte.springBootSecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {
    @GetMapping("/myAccount")
public String getAccountsDetails() {
    return "here is Account details from DB";
    }
}
