package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Employee;
import com.manament.payroll.PayRollSoftware.models.Dtos.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto save(EmployeeDto employee);
    List<EmployeeDto> getAll();

    EmployeeDto getById(Long id);

    EmployeeDto update(Long id, EmployeeDto employee);

    void delete(Long id);
}