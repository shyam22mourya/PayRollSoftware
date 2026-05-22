package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manament.payroll.PayRollSoftware.models.enums.CourseType;
import com.manament.payroll.PayRollSoftware.models.enums.EducationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationDto {
    private String id;
    private EducationType educationType;
    private String course;
    private CourseType courseType;
    private LocalDateTime courseStartDate;
    private String collegeName;
    private String university;
    private String employeeId;
}