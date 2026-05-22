package com.manament.payroll.PayRollSoftware.entities.payroll;


import com.manament.payroll.PayRollSoftware.entities.Employee;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "salary_structures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalaryStructure {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private Double ctcAnnual;
    private Double ctcMonthly;

    private Double basic;
    private Double hra;
    private Double conveyance;
    private Double medical;
    private Double specialAllowance;

    private LocalDate effectiveDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}