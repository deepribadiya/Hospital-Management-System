package com.example.demo.Controller;


import com.example.demo.Model.Doctor;
import com.example.demo.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admin/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;


    @PostMapping("save")
    public ResponseEntity<Doctor> save(@RequestBody Doctor doctor){
        return ResponseEntity.ok(doctorService.savedoctor(doctor));
    }

    @GetMapping("getalldoctor")
    public List<Doctor> getall(){
        return doctorService.getAllDoctor();
    }

    @GetMapping("/{id}")
    public Doctor getById(@PathVariable Long id){
        return doctorService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
         doctorService.deletebyid(id);
         return "doctor deletes successfully";
    }

}
