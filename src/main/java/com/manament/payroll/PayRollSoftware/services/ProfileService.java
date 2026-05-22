package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Education;
import com.manament.payroll.PayRollSoftware.entities.Profile;

import java.util.List;

public interface ProfileService{
    Profile save(Profile education);
    List<Profile> getAll();
    Profile getById(Long id);
    Profile update(Long id, Profile education);
    void delete(Long id);
}