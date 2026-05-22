package com.manament.payroll.PayRollSoftware.models.Dtos;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccountDto {
    private String id;
    private String accountHolderName;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
    private String branchName;
    private String city;
    private Boolean primaryAccount;
    private LocalDateTime createdAt;
    private Long  employeeId;
}