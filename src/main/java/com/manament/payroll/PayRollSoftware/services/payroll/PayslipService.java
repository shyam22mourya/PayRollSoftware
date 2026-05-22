package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.Payslip;
import com.manament.payroll.PayRollSoftware.models.Dtos.PayslipDto;

import java.util.List;

public interface PayslipService{
    PayslipDto save(PayslipDto companyAddress);
    List<PayslipDto> getAll();
    PayslipDto getById(Long id);
    PayslipDto update(Long id, PayslipDto companyAddress);
    void delete(Long id);
}