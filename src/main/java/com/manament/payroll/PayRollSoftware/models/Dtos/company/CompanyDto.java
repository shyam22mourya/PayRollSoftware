package com.manament.payroll.PayRollSoftware.models.Dtos.company;

import com.manament.payroll.PayRollSoftware.models.model.SocialProfile;
import com.manament.payroll.PayRollSoftware.models.model.company.CompanyDetails;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyDto {

    private String id;

    private String companyCode;   // CMP001

    private String companyLogo;

    private CompanyDetails overview;

    private SocialProfile socialProfile;

    private List<CompanyAddressDto> addresses;

    private List<CompanyPolicyDto> policies;
}