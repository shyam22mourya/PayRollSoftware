package com.manament.payroll.PayRollSoftware.entities.payroll;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payslips")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payslip {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    private LocalDateTime generatedDate;
    private String fileUrl;
    private Boolean downloaded;

    @OneToOne
    @JoinColumn(name = "payroll_id")
    private PayRoll payroll;
}