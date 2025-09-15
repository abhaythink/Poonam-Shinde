package com.Service;

import java.util.*;

import com.Entity.SimpleUser;
import com.Exception.DuplicateUser;
import com.Exception.UserNotFound;
import com.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository uresp;

    public String save(SimpleUser user) {
        if (uresp.findByUsername(user.getUsername()).isPresent()) {
            throw new DuplicateUser("UserName " + user.getUsername() + " already Exists___!");
        }
        if (uresp.findByEmail(user.getEmail()).isPresent()) {
            throw new DuplicateUser("Email " + user.getEmail() + " already Exists__!");
        }
        uresp.save(user);
        return "Record saved successfully___";
    }

    public List<SimpleUser> findall() {
        return uresp.findAll();
    }

    public SimpleUser findbyid(long id) {
        return uresp.findById(id)
                .orElseThrow(() -> new UserNotFound("User With id " + id + " Not Found__!"));
    }

}
