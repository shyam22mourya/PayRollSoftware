package com.manament.payroll.PayRollSoftware.entities.payroll;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payroll_deductions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayrollDeduction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    private String componentName;
    private Double amount;

    @ManyToOne
    @JoinColumn(name = "payroll_id")
    private PayRoll payroll;
}