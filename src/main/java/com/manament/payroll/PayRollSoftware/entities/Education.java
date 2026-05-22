package com.manament.payroll.PayRollSoftware.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manament.payroll.PayRollSoftware.models.enums.CourseType;
import com.manament.payroll.PayRollSoftware.models.enums.EducationType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
@Entity
@Data
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    @Enumerated(EnumType.STRING)
    private EducationType educationType;

    private String course;

    @Enumerated(EnumType.STRING)
    private CourseType courseType;

    private LocalDateTime courseStartDate;
    private String collegeName;
    private String university;

    // ✅ Correct mapping
    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonIgnore
    private Employee employee;
}