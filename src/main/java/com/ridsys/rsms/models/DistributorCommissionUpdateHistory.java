package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Entity
@Data
@Table(name="distributorCommissionUpdateHistory")
public class DistributorCommissionUpdateHistory {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "oldcommission", nullable = false)
    private double oldCommission=0;

    @Column(name = "newcommission", nullable = false)
    private double newCommission=0;

    @Column(name = "updateddate")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updatedDate;

    @Column(name = "operatorid", nullable = false)
    private int operatorId=0;

    @Column(name = "distributorid", nullable = false)
    private int distributorId=0;

    @Column(name = "packageid", nullable = false)
    private int packageId=0;

    @Column(name = "oldmsoamount", nullable = false)
    private double oldMsoAmount=0;

    @Column(name = "newmsoamount", nullable = false)
    private double newMsoAmount=0;

   
	public DistributorCommissionUpdateHistory(double newMsoAmount,double oldMsoAmount, double newCommission,double oldCommission,int operatorId, int packageId,int distributorId , String updatedDate
			) {
		super();
		this.oldCommission = oldCommission;
		this.newCommission = newCommission;
		this.updatedDate = updatedDate;
		this.operatorId = operatorId;
		this.distributorId = distributorId;
		this.oldMsoAmount = oldMsoAmount;
		this.newMsoAmount = newMsoAmount;
		this.packageId=packageId;
	}
    
    
    

}
