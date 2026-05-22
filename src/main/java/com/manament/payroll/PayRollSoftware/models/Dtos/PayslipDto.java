package com.manament.payroll.PayRollSoftware.models.Dtos;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayslipDto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;

    private LocalDateTime generatedDate;
    private String fileUrl;
    private Boolean downloaded;
    private String  payrollId;
}