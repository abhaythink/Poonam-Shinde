package com.Repository;

import java.util.*;

import com.Entity.SimpleUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<SimpleUser, Long> {
    Optional<SimpleUser> findByUsername(String uname);

    Optional<SimpleUser> findByEmail(String email);
}
