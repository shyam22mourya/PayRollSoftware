package com.manament.payroll.PayRollSoftware.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Family {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  String id ;
    private  String name ;
    private  String relation ;
    private  String dateOfBirth ;
    private  String depandent ;
    private  String phoneNumber ;
    private  Boolean Emergency ;

    // ✅ Correct mapping
    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonIgnore
    private Employee employee;
}
