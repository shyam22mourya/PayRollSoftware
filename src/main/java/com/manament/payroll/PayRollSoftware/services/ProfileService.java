package com.manament.payroll.PayRollSoftware.services;
import com.manament.payroll.PayRollSoftware.models.Dtos.ProfileDto;

import java.util.List;

public interface ProfileService{
    ProfileDto save(ProfileDto education);
    List<ProfileDto> getAll();
    ProfileDto getById(Long id);
    ProfileDto update(Long id, ProfileDto education);
    void delete(Long id);
}