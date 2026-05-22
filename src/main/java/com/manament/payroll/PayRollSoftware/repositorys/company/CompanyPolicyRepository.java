package com.manament.payroll.PayRollSoftware.repositorys.company;

import com.manament.payroll.PayRollSoftware.entities.company.CompanyPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyPolicyRepository extends JpaRepository<CompanyPolicy, String> {
}