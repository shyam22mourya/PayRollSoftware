package com.manament.payroll.PayRollSoftware.models.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class ContactInfo{
    private  String officialEmailId ;
    private  String phoneNumber ;
    private  String personalEmailId ;
    private String alternatePhoneNumber ;
}
