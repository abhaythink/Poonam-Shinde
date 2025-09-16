package com.Repository;

import com.Entity.SecureUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<SecureUser, Long> {
    Optional<SecureUser> findByUsername(String username);
}
