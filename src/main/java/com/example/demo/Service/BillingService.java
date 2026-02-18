package com.example.demo.Service;


import com.example.demo.Model.Appointment;
import com.example.demo.Model.Billing;
import com.example.demo.Repository.AppointmentRepository;
import com.example.demo.Repository.BillingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillingService {


    @Autowired
    private BillingRepository billingRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;


    public Billing genratebill(Long appointment_id , Billing billing){

        Appointment appointment = appointmentRepository.findById(appointment_id).orElseThrow(()
                            -> new  RuntimeException("Appointment not found"));


        billing.setAppointment(appointment);

        // calculate bill total
        double roomTotal = billing.getRoomDays() * billing.getRoomChargePerDay();

        double total = roomTotal + billing.getMedicineCharge() + billing.getTestCharge();

        billing.setTotalAmount(total);

        return billingRepository.save(billing);
    }


    public List<Billing> getall(){
        return billingRepository.findAll();
    }
}
