package com.manament.payroll.PayRollSoftware.models.Dtos.company;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyPolicyDto {
    private String id;
    private String policyName;
    private String fileUrl;   // uploaded pdf/doc path
    private String companyId;

}