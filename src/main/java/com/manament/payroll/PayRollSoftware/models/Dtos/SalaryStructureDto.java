package com.manament.payroll.PayRollSoftware.models.Dtos;


import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalaryStructureDto {
    private String id;
    private  String employee ;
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