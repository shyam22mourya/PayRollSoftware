package com.manament.payroll.PayRollSoftware.models.model.work;
import com.manament.payroll.PayRollSoftware.models.enums.EmployeeType;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.time.LocalDate;

@Data
@Embeddable
public class BasicInfo {

    private LocalDate dateOfJoining;  // 16/03/2026
    private Integer probationPeriod;  // 180 (days)
    private EmployeeType employeeType;

    private String workLocation;      // Game Studio
    private Boolean  probationStatus;

    private Integer workExperience;   // in months or years
    private String status ;
}