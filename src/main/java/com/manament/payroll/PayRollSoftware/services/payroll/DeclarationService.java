package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.Declaration;
import java.util.List;

public interface DeclarationService{
    Declaration save(Declaration companyAddress);
    List<Declaration> getAll();
    Declaration getById(Long id);
    Declaration update(Long id, Declaration companyAddress);
    void delete(Long id);
}