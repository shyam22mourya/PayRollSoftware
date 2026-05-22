package com.manament.payroll.PayRollSoftware.services.payroll;

import com.manament.payroll.PayRollSoftware.models.Dtos.PayrollDeduction;

import java.util.List;

public interface PayrollDeductionService{
    PayrollDeduction save(PayrollDeduction companyAddress);
    List<PayrollDeduction> getAll();
    PayrollDeduction getById(Long id);
    PayrollDeduction update(Long id, PayrollDeduction companyAddress);
    void delete(Long id);
}