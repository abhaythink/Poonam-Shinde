package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.AOP;
@Repository
public interface AOPrepository extends JpaRepository<AOP, Long> {

}
