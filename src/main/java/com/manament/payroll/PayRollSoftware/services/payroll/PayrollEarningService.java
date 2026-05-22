package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.PayrollEarning;

import java.util.List;

public interface PayrollEarningService{
    PayrollEarning save(PayrollEarning companyAddress);
    List<PayrollEarning> getAll();
    PayrollEarning getById(Long id);
    PayrollEarning update(Long id, PayrollEarning companyAddress);
    void delete(Long id);
}