package com.manament.payroll.PayRollSoftware.repositorys.company;

import com.manament.payroll.PayRollSoftware.entities.company.CompanyAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyAddressRepository extends JpaRepository<CompanyAddress, String> {
}