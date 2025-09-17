package com.Controller;

import com.Entity.Patient;
import com.Entity.PatientDTO;
import com.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    PatientService service;

    @PostMapping("/add")
    public String save(@RequestBody Patient p) {
        return service.save(p);
    }

    @GetMapping("/findAll")
    public List<Patient> findAll() {
        return service.findAll();
    }

    @GetMapping("/findByDisease")
    public List<PatientDTO> findByDisease(@RequestParam String dis) {
        return service.findByDisease(dis);
    }

    @PutMapping("/update")
    public String update(@RequestParam long id, @RequestBody PatientDTO p) {
        return service.update(id, p);
    }
}
