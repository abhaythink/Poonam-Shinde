package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {

    @GetMapping("/common/info")
    public String commonInfo() {
        return "This page is accessible by any logged-in user (USER or ADMIN).";
    }

    @GetMapping("/public/info")
    public String publicInfo() {
        return "This page is PUBLIC. No login required!";
    }
}
