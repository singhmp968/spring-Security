package com.eazyByte.springBootSecurity.controller;

import com.eazyByte.springBootSecurity.model.Customer;
import com.eazyByte.springBootSecurity.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Customer customer) {
        try {
            customer.setPwd(passwordEncoder.encode(customer.getPwd()));
             Customer savedCustomer=customerRepository.save(customer);
             if (savedCustomer.getId()>0) {
                 return ResponseEntity.status(HttpStatus.CREATED)
                                 .body("User registered successfully");

             }else{
                 return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .body("Error registering user");
             }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("Error registering user: " + e.getMessage());

        }
    }
}
