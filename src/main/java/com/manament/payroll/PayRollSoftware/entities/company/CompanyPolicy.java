package com.manament.payroll.PayRollSoftware.entities.company;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CompanyPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    private String policyName;

    private String fileUrl;   // uploaded pdf/doc path

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}