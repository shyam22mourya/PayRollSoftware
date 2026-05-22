package com.manament.payroll.PayRollSoftware.models.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class EmployeeAddress {
    private Address currentAddress;
    private Address permanentAddress;
}
