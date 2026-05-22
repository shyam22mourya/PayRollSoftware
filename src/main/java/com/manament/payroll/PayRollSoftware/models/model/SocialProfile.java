package com.manament.payroll.PayRollSoftware.models.model;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class SocialProfile {
    private  String linkdin ;
    private  String facebook ;
    private  String twitter ;
    private  String instagram ;
}
