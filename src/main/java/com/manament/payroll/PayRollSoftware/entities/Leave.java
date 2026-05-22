package com.manament.payroll.PayRollSoftware.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manament.payroll.PayRollSoftware.models.enums.HalfDayType;
import com.manament.payroll.PayRollSoftware.models.enums.LeaveStatus;
import com.manament.payroll.PayRollSoftware.models.enums.LeaveType;
import com.manament.payroll.PayRollSoftware.models.enums.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
@Entity
@Table(name = "employee_leave")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private LeaveType leaveType;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private HalfDayType startHalf;

    @Enumerated(EnumType.STRING)
    private HalfDayType endHalf;

    private String reason;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status; // PENDING, APPROVED, REJECTED

    // ✅ Employee relation
    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonIgnore
    private Employee employee;
}