package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.models.Dtos.PayrollEarningDto;

import java.util.List;

public interface PayrollEarningService{
    PayrollEarningDto save(PayrollEarningDto companyAddress);
    List<PayrollEarningDto> getAll();
    PayrollEarningDto getById(Long id);
    PayrollEarningDto update(Long id, PayrollEarningDto companyAddress);
    void delete(Long id);
}