package com.manament.payroll.PayRollSoftware.entities.payroll;

import com.manament.payroll.PayRollSoftware.entities.Employee;
import com.manament.payroll.PayRollSoftware.models.enums.AddressType;
import com.manament.payroll.PayRollSoftware.models.enums.LeaveStatus;
import jakarta.persistence.*;

@Entity
public class Declaration {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @ManyToOne
    @JoinColumn(name="employee_id")
    private Employee employee;

    private String declarationType;   // 80C, HRA, 80D
    private Double amount;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
}