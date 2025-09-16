package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
    @GetMapping("admin/home")
    public String adminHome() {
        return "Hello Admin, welcome to your dashboard!";
    }
}
