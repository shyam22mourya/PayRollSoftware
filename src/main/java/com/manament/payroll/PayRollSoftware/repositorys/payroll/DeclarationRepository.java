package com.manament.payroll.PayRollSoftware.repositorys.payroll;

import com.manament.payroll.PayRollSoftware.entities.payroll.Declaration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeclarationRepository extends JpaRepository<Declaration, String> {
}