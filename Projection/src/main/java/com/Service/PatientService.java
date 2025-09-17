package com.Service;

import com.Entity.Patient;
import com.Entity.PatientDTO;
import com.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PatientService {
    @Autowired
    PatientRepository presp;

    public String save(Patient p) {
        if (p.getAge() <= 0) {
            p.setAge(0);
        } else {
            presp.save(p);
        }
        return "patient saved successfully___";
    }

    //find from  entity
    public List<Patient> findAll() {
        return presp.findAll();
    }

    //find from DTO
    public List<PatientDTO> findByDisease(String Disease) {
        return presp.FindByDisease(Disease);
    }

    //updating Disease using DTO
    public String update(long id, PatientDTO patientDTO) {
        Patient exists = presp.findById(id).orElse(null);

        if (exists == null) {
            return "Record Not found";
        }
        if (patientDTO.getDisease() == null) {
            return "No disease provided for update__";
        }

        exists.setDisease(patientDTO.getDisease());
        presp.save(exists);
        return "Disease updated Successfully___";
    }

}
