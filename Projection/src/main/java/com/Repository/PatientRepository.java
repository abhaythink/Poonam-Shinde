package com.Repository;

import com.Entity.Patient;
import com.Entity.PatientDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    @Query("SELECT new com.Entity.PatientDTO(p.name, p.age, p.disease) FROM Patient p WHERE p.disease = :disease")
    List<PatientDTO> FindByDisease(String disease);
}
