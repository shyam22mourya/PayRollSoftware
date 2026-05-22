package com.manament.payroll.PayRollSoftware.models.model;

import com.manament.payroll.PayRollSoftware.models.enums.HouseType;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class Address {
    private  String addressLine1 ;
    private  String addressLine2 ;
    private  String country ;
    private  String state ;
    private  String city ;
    private  String pincode ;
    private HouseType houseType ;
    private  Boolean paramentAddressAsSame ;
    private String  staySinceLiving ;
    private String livingInCurrentCity ;

}
