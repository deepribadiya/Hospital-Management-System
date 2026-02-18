package com.example.demo.DTO;

import com.example.demo.Model.Appointment;
import com.example.demo.Model.Doctor;
import com.example.demo.Model.Patient;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AppointmentResponse {

    private Long appointment_id;
    private Doctor doctor;
    private Patient patient;
    private LocalDate date;
    private String status;


}
