package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Education;
import com.manament.payroll.PayRollSoftware.entities.Leave;

import java.util.List;

public interface LeaveService{
    Leave save(Leave leave);
    List<Leave> getAll();
    Leave getById(Long id);
    Leave update(Long id, Leave leave);
    void delete(Long id);
}