package com.manament.payroll.PayRollSoftware.entities;

import com.manament.payroll.PayRollSoftware.models.model.*;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Data
@Entity
@Table(name = "profile_Data")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    @Embedded
    private PersonalInfo personalInfo;
    @Embedded
    private ContactInfo contactInfo;
    @ElementCollection
    private List<Address> address;
    @Embedded
    private SocialProfile socialProfile;
}
