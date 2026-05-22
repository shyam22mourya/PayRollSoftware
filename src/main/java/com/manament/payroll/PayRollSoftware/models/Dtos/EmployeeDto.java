package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.manament.payroll.PayRollSoftware.entities.Attendance;
import com.manament.payroll.PayRollSoftware.entities.Employee;
import com.manament.payroll.PayRollSoftware.models.enums.Department;
import com.manament.payroll.PayRollSoftware.models.enums.EmployeeType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

    private Long employeeId;

    private Department department;

    private Department subDepartment ;

    // basic info
    private LocalDate dateOfJoining;  // 16/03/2026
    private Integer probationPeriod;// 180 (days)
    private EmployeeType employeeType;
    private String workLocation;      // Game Studio
    private Boolean  probationStatus;

    private Integer workExperience;   // in months or years
    private String status ;

    // workHistory
    private LocalDateTime from;

    private LocalDateTime to;


    // workInfo
    private  String designation ;
    private  String jobTitle ;

    // self relation (manager)
    private EmployeeDto manager;

    private List<Employee> subordinates;

    // profile
    private String profileId;

    // education
    private List<String> educations;

    // family
    private List<String> familyMembers;

    // attendance
    private List<String> attendances;

    // payroll
    private List<PayRollDto> payrolls;

    // salary structure
    private SalaryStructureDto salaryStructure;

    // bank accounts
    private List<String> bankAccountNumber ;
}