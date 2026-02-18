package com.example.demo.Controller;


import com.example.demo.Model.Appointment;
import com.example.demo.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("admin/appointment")
public class AppointmentController {


    @Autowired
    private AppointmentService appointmentService;


    @PostMapping("/{create}/{p_id}/{doctor_id}")
    public Appointment bookappointment(@PathVariable  Long p_id, @PathVariable  Long doctor_id, @RequestBody Appointment appointment){

        return appointmentService.createappointment(p_id, doctor_id, appointment);
    }

    @GetMapping("allappointment")
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAll();
    }

}
