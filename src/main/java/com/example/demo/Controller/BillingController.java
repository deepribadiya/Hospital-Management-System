package com.example.demo.Controller;


import com.example.demo.Model.Billing;
import com.example.demo.Service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("biling")
@RequiredArgsConstructor
public class BillingController {


    @Autowired
    private BillingService billingService;

    @PostMapping("/{appointment_id}")
    public Billing genratebill(@PathVariable Long appointment_id ,@RequestBody Billing billing){

        return  billingService.genratebill(appointment_id, billing);

    }

    @GetMapping("allbiling")
    public List<Billing> getAllBilling(){
        return billingService.getall();
    }

}
