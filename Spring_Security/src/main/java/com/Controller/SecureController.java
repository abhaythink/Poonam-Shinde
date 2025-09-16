package com.Controller;

import com.Entity.SecureUser;
import com.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class SecureController {
    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    //  Register new user (anyone can access)
    @PostMapping("/register")
    public String register(@RequestBody SecureUser user) {
        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userService.save(user);
    }

    //  Accessible only to ADMIN
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<SecureUser> getAllUsers() {
        return userService.findall();
    }

    // Accessible only to USER
//    @GetMapping("/profile")
//    @PreAuthorize("hasRole('USER')")
//    public SecureUser getUserProfile(@RequestParam String username) {
//        return userService.findbyusername(username);
//    }
    @GetMapping("/profile/{username}")
    @PreAuthorize("hasRole('USER')")
    public SecureUser getUserProfile(@PathVariable String username) {
        return userService.findbyusername(username);
    }

}