package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Attendance;

import java.util.List;

public interface AttendenceService{
    Attendance save(Attendance attendance);
    List<Attendance> getAll();
    Attendance getById(Long id);
    Attendance update(Long id, Attendance attendance);
    void delete(Long id);
}