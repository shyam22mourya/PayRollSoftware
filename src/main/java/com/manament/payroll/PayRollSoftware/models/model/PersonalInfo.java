package com.manament.payroll.PayRollSoftware.models.model;

import com.manament.payroll.PayRollSoftware.models.enums.Gender;
import jakarta.persistence.Embeddable;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Embeddable
public class PersonalInfo {
    private  String name ;
    private  String middleName ;
    private String lastName ;
    private LocalDateTime dateOfBirth;
    private Gender Gender ;
    private String bloodGroup ;
    private Boolean MaritalStatus ;
    private  Boolean isEmployeeDisable ;
}

