package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.manament.payroll.PayRollSoftware.models.model.Address;
import com.manament.payroll.PayRollSoftware.models.model.ContactInfo;
import com.manament.payroll.PayRollSoftware.models.model.PersonalInfo;
import com.manament.payroll.PayRollSoftware.models.model.SocialProfile;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileDto {

    private String id;

    private PersonalInfo personalInfo;

    private ContactInfo contactInfo;

    private List<Address> address;

    private SocialProfile socialProfile;
}