package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.models.Dtos.AttendanceDto;

import java.util.List;

public interface AttendenceService{
    AttendanceDto save(AttendanceDto attendance);
    List<AttendanceDto> getAll();
    AttendanceDto getById(Long id);
    AttendanceDto update(Long id, AttendanceDto attendance);
    void delete(Long id);
}