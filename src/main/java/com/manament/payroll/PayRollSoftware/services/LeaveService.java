package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.models.Dtos.LeaveDto;

import java.util.List;

public interface LeaveService{
    LeaveDto save(LeaveDto leave);
    List<LeaveDto> getAll();
    LeaveDto getById(Long id);
    LeaveDto update(Long id, LeaveDto leave);
    void delete(Long id);
}