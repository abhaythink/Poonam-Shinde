package com.Service;

import java.util.*;

import com.Entity.SecureUser;
import com.Exception.DuplicateUsername;
import com.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository uresp;

    public String save(SecureUser user) {
        if (uresp.findByUsername(user.getUsername()).isPresent()) {
            throw new DuplicateUsername("Duplicate user found with " + user.getUsername() + " Username");
        }
        uresp.save(user);
        return "Record added successfully____";
    }

    public List<SecureUser> findall() {
        return uresp.findAll();
    }

    public SecureUser findbyusername(String username) {
        return uresp.findByUsername(username).orElse(null);
    }
}
