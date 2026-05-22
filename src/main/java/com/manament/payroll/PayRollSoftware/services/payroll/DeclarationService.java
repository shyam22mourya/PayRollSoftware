package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.models.Dtos.DeclarationDto;
import java.util.List;

public interface DeclarationService{
    DeclarationDto save(DeclarationDto companyAddress);
    List<DeclarationDto> getAll();
    DeclarationDto getById(Long id);
    DeclarationDto update(Long id, DeclarationDto companyAddress);
    void delete(Long id);
}