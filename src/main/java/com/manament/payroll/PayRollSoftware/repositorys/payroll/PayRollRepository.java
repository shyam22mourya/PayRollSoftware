package com.manament.payroll.PayRollSoftware.repositorys.payroll;

import com.manament.payroll.PayRollSoftware.entities.payroll.PayRoll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayRollRepository extends JpaRepository<PayRoll, String> {
}