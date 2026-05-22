package com.manament.payroll.PayRollSoftware.models.Dtos.company;

import com.manament.payroll.PayRollSoftware.models.enums.AddressType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CompanyAddressDto {
    private String id;
    private AddressType addressType;

    private String companyName;
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String country;
    private String pincode;
    private String companyId;
}