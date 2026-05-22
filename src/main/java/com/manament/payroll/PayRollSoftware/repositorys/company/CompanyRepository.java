package com.manament.payroll.PayRollSoftware.repositorys.company;

import com.manament.payroll.PayRollSoftware.entities.company.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, String> {

}