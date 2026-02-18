package com.example.demo.Service;


import com.example.demo.Model.Patient;
import com.example.demo.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {


    @Autowired
    private PatientRepository patientRepository;


    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return  patientRepository.findById(id).orElseThrow();
    }

    public String deletePatient(Long id) {
        if (!patientRepository.existsById(id)){
            return "patient not found";
        }

        patientRepository.deleteById(id);
        return "patient delete sucessfully";
    }

}
