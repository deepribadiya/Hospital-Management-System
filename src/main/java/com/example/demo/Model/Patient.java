package com.example.demo.Model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "patient ")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long p_id;

    private String name;
    private int age;
    private String gender;
    private String disease;
    private String phone;


    @OneToMany(mappedBy = "patient" , cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Appointment> patientAppointments;


}
