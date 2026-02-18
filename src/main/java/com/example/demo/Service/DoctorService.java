package com.example.demo.Service;


import com.example.demo.Model.Doctor;
import com.example.demo.Repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {


    @Autowired
    private DoctorRepository doctorRepository;


    public Doctor savedoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctor(){
        return doctorRepository.findAll();
    }

    public Doctor getById(Long id){
        return doctorRepository.findById(id).orElseThrow();
    }

    public String deletebyid(Long id)
    {
        if (!doctorRepository.existsById(id)) {
        return "doctor not found";
        }
        doctorRepository.deleteById(id);
        return "doctor delete sucessfully";
    }

}

