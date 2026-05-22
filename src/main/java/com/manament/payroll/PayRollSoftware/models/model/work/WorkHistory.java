package com.manament.payroll.PayRollSoftware.models.model.work;

import com.manament.payroll.PayRollSoftware.models.enums.Department;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Embeddable
public class WorkHistory {
   private LocalDateTime from ;
   private  LocalDateTime to ;
}
