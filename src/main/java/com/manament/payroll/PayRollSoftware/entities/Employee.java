package com.manament.payroll.PayRollSoftware.entities;

import com.manament.payroll.PayRollSoftware.entities.payroll.BankAccount;
import com.manament.payroll.PayRollSoftware.entities.payroll.PayRoll;
import com.manament.payroll.PayRollSoftware.entities.payroll.SalaryStructure;
import com.manament.payroll.PayRollSoftware.models.enums.Department;
import com.manament.payroll.PayRollSoftware.models.enums.EmployeeType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "employee")
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Enumerated(EnumType.STRING)
    private Department department;

    @Enumerated(EnumType.STRING)
    private Department subDepartment ;

    // basic info
    private LocalDate dateOfJoining;  // 16/03/2026
    private Integer probationPeriod;// 180 (days)
    @Enumerated(EnumType.STRING)
    private EmployeeType employeeType;
    private String workLocation;      // Game Studio
    private Boolean  probationStatus;

    private Integer workExperience;   // in months or years
    private String status ;

    // workHistory
    @Column(name = "work_from")
    private LocalDateTime from;

    @Column(name = "work_to")
    private LocalDateTime to;


    // workInfo
    private  String designation ;
    private  String jobTitle ;

    // self relation (manager)
    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Employee manager;

    @OneToMany(mappedBy = "manager")
    private List<Employee> subordinates;

    // profile
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id")
    private Profile profile;

    // education
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Education> education;

    // family
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Family> familyMembers;

    // attendance
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Attendance> attendances;

    // payroll
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<PayRoll> payrolls;

    // salary structure
    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
    private SalaryStructure salaryStructure;

    // bank accounts
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<BankAccount> bankAccounts;
}