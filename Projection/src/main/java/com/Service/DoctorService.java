package com.Service;

import com.Entity.Doctor;
import com.Entity.Projection;
import com.Repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DoctorService {
    @Autowired
    DoctorRepository dresp;

    public String save(Doctor d) {
        dresp.save(d);
        return "Doctor info saved successfully_____-.-";
    }

    public List<Doctor> findall() {
        return dresp.findAll();
    }

    public List<Projection> findbyspe(String spe){
        return dresp.findBySpecialization(spe);
    }
}
