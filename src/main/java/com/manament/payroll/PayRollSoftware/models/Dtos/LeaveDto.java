package com.manament.payroll.PayRollSoftware.models.Dtos;

import com.manament.payroll.PayRollSoftware.models.enums.HalfDayType;
import com.manament.payroll.PayRollSoftware.models.enums.LeaveStatus;
import com.manament.payroll.PayRollSoftware.models.enums.LeaveType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LeaveDto {
    private Long id;
    private LeaveType leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private HalfDayType startHalf;
    private HalfDayType endHalf;
    private String reason;
    private LeaveStatus status; // PENDING, APPROVED, REJECTED
    private Long employeeId ;
}