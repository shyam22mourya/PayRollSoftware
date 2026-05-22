package com.manament.payroll.PayRollSoftware.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manament.payroll.PayRollSoftware.models.enums.Status;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "attendance")
public class  Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  String id ;
    private LocalDateTime date ;
    private LocalTime inTime ;
    private LocalTime outTime ;
    @Enumerated(EnumType.STRING)
    private Status status ;
    private  String during ;
    private  String overTimeduration ;
    private  String breakDuration ;
    private  String breaks ;
    private  String action ;

    // ✅ Correct mapping
    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonIgnore
    private Employee employee;


    // ✅ Optional: link leave
    @ManyToOne
    @JoinColumn(name = "leave_id")
    @JsonIgnore
    private Leave leave;
}
