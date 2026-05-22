package com.manament.payroll.PayRollSoftware.models.Dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FamilyDto {
    private  String id ;
    private  String name ;
    private  String relation ;
    private  String dateOfBirth ;
    private  String depandent ;
    private  String phoneNumber ;
    private  Boolean Emergency ;
    private  String employeeId ;
}
