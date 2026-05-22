package com.manament.payroll.PayRollSoftware.entities.company;

import com.manament.payroll.PayRollSoftware.models.enums.AddressType;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CompanyAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @Enumerated(EnumType.STRING)
    private AddressType addressType;

    private String companyName;
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String country;
    private String pincode;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}