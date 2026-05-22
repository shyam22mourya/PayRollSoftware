package com.manament.payroll.PayRollSoftware.models.model.company;

import jakarta.persistence.Embeddable;
import lombok.Data;

    @Data
    @Embeddable
    public class CompanyDetails {
        private String registeredCompanyName;
        private String brandName;
        private String officialEmail;
        private String officialContact;
        private String website;
        private String domainName;
        private String industryType;
    }

