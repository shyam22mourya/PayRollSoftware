package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.Payslip;

import java.util.List;

public interface PayslipService{
    Payslip save(Payslip companyAddress);
    List<Payslip> getAll();
    Payslip getById(Long id);
    Payslip update(Long id, Payslip companyAddress);
    void delete(Long id);
}