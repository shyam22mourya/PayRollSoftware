package com.manament.payroll.PayRollSoftware.models.Dtos;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayrollEarningDto {
    private String id;
    private String componentName;
    private Double amount;
    private  String payRollId ;
}