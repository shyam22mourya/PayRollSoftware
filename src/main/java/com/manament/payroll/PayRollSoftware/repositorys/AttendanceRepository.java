package com.manament.payroll.PayRollSoftware.repositorys;

import com.manament.payroll.PayRollSoftware.entities.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, String> {
}