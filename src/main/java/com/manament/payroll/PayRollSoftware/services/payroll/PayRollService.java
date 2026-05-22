package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.PayRoll;
import com.manament.payroll.PayRollSoftware.models.Dtos.PayRollDto;

import java.util.List;

public interface PayRollService{
    PayRollDto save(PayRollDto companyAddress);
    List<PayRollDto> getAll();
    PayRollDto getById(Long id);
    PayRollDto update(Long id, PayRollDto companyAddress);
    void delete(Long id);
}