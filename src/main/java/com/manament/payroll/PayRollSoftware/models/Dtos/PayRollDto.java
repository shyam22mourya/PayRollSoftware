package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.manament.payroll.PayRollSoftware.models.enums.PayrollStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayRollDto {
    private String id;
    private  String employeeId ;
    private Integer year;
    private Integer month;
    private Double basicSalary;
    private Double grossSalary;
    private Double totalAllowances;
    private Double totalDeductions;
    private Double netSalary;
    private PayrollStatus status;
    private LocalDate paymentDate;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<PayrollEarningDto> earnings;
    private List<PayrollDeduction> deductions;
    private String payslipId;
}
