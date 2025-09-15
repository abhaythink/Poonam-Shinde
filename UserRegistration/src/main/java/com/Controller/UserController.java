package com.Controller;

import com.Entity.SimpleUser;
import com.Service.UserService;

import java.util.*;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private  UserService service;

    @PostMapping("/save")
    public String save(@Valid @RequestBody SimpleUser user) {
        return service.save(user);
    }

    @GetMapping("/findAll")
    public List<SimpleUser> findall() {
        return service.findall();
    }

    @GetMapping("/findbyid")
    public SimpleUser findbyid(@RequestParam long id) {
        return service.findbyid(id);
    }
}
