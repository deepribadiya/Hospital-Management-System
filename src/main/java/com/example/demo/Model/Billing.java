package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "billing")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Billing {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long bill_id;

    @OneToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    private Integer roomDays;
    private Double roomChargePerDay;
    private Double medicineCharge;
    private Double testCharge;
    private Double totalAmount;


}
