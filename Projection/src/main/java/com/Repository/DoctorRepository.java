package com.Repository;

import com.Entity.Doctor;
import com.Entity.Projection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    public List<Projection> findBySpecialization(String specialization);
}
