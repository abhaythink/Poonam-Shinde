package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @GetMapping("/user/home")
    public String userHome() {
        return "Hello Poonam (User),Welcome to your dashboard";
    }
}
