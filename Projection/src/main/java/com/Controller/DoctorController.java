package com.Controller;

import com.Entity.Doctor;
import com.Entity.Projection;
import com.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DoctorController {
    @Autowired
    DoctorService service;

    @PostMapping("/add")
    public String save(@RequestBody Doctor d) {

        return service.save(d);
    }

    @GetMapping("/find-all")
    public List<Doctor> find_all() {
        return service.findall();
    }

    @GetMapping("/by-specialization")
    public List<Projection> find_by_spe(@RequestParam String spe) {
        return service.findbyspe(spe);
    }
}
