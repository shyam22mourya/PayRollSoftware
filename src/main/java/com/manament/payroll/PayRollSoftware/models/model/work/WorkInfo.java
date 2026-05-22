package com.manament.payroll.PayRollSoftware.models.model.work;

import com.manament.payroll.PayRollSoftware.models.enums.Department;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class WorkInfo {
//    private  String designation ;
    private  String jobTitle ;

}
