package com.manament.payroll.PayRollSoftware.entities.payroll;

import com.manament.payroll.PayRollSoftware.entities.Employee;
import com.manament.payroll.PayRollSoftware.models.enums.PayrollStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "payrolls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayRoll {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private Integer year;
    private Integer month;

    private Double basicSalary;
    private Double grossSalary;
    private Double totalAllowances;
    private Double totalDeductions;
    private Double netSalary;

    @Enumerated(EnumType.STRING)
    private PayrollStatus status;

    private LocalDate paymentDate;
    private String remarks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "payroll", cascade = CascadeType.ALL)
    private List<PayrollEarning> earnings;

    @OneToMany(mappedBy = "payroll", cascade = CascadeType.ALL)
    private List<PayrollDeduction> deductions;

    @OneToOne(mappedBy = "payroll", cascade = CascadeType.ALL)
    private Payslip payslip;
}
