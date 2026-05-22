package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.PayRoll;

import java.util.List;

public interface PayRollService{
    PayRoll save(PayRoll companyAddress);
    List<PayRoll> getAll();
    PayRoll getById(Long id);
    PayRoll update(Long id, PayRoll companyAddress);
    void delete(Long id);
}