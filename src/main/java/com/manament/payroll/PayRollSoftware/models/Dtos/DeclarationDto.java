package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.manament.payroll.PayRollSoftware.models.enums.LeaveStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeclarationDto {
    private String id;
    private String companyId;
    private String declarationType;   // 80C, HRA, 80D
    private Double amount;
    private LeaveStatus status;
}