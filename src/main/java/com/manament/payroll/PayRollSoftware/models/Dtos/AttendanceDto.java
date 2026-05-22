package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manament.payroll.PayRollSoftware.entities.Leave;
import com.manament.payroll.PayRollSoftware.models.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceDto {

    private  String id ;
    private LocalDateTime date ;
    private LocalTime inTime ;
    private LocalTime outTime ;
    private Status status ;
    private  String during ;
    private  String overTimeduration ;
    private  String breakDuration ;
    private  String breaks ;
    private  String action ;

    private Long employeeId ;
    private String leaveId;
}
