package com.manament.payroll.PayRollSoftware.models.Dtos;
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
    private PayRollDto payroll;
}