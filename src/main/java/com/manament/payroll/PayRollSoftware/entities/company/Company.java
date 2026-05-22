package com.manament.payroll.PayRollSoftware.entities.company;
import com.manament.payroll.PayRollSoftware.models.model.SocialProfile;
import com.manament.payroll.PayRollSoftware.models.model.company.CompanyDetails;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String  id;

    private String companyCode;   // CMP001
    private String companyLogo;

    @Embedded
    private CompanyDetails overview;

    @Embedded
    private SocialProfile socialProfile;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<CompanyAddress> addresses;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<CompanyPolicy> policies;
}