package com.example.demo.Service;

import com.example.demo.Model.Appointment;
import com.example.demo.Model.Doctor;
import com.example.demo.Model.Patient;
import com.example.demo.Repository.AppointmentRepository;
import com.example.demo.Repository.DoctorRepository;
import com.example.demo.Repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    @Autowired
    private final AppointmentRepository appointmentRepository;

    @Autowired
    private final PatientRepository patientRepository;

    @Autowired
    private final DoctorRepository doctorRepository;



    public Appointment createappointment (Long p_id , Long doctor_id, Appointment appointment){

        Patient patient = patientRepository.findById(p_id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(doctor_id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));


        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }


    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }


}
