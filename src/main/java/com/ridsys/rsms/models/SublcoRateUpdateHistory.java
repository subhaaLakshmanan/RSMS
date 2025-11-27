package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="sublco_rate_update_history")
public class SublcoRateUpdateHistory {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto increment field for the primary key
    private int id;

    @Column(name = "old_sublco_rate", nullable = false, columnDefinition = "double default 0")
    private double oldSublcoRate=0;

    @Column(name = "new_sublco_rate", nullable = false, columnDefinition = "double default 0")
    private double newSublcoRate=0;

    @Column(name = "updated_date")
    @JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
    private String updatedDate;

    @Column(name = "retailer_id", nullable = false, columnDefinition = "int default 0")
    private int retailerId=0;

    @Column(name = "operator_id", nullable = false, columnDefinition = "int default 0")
    private int operatorId=0;

    @Column(name = "package_id", nullable = false, columnDefinition = "int default 0")
    private int packageId=0;

    @Column(name = "old_mso_amount", nullable = false, columnDefinition = "double default 0")
    private double oldMsoAmount=0;

    @Column(name = "new_mso_amount", nullable = false, columnDefinition = "double default 0")
    private double newMsoAmount=0;

	public SublcoRateUpdateHistory( double oldMsoAmount, double newMsoAmount,double oldSublcoRate, double newSublcoRate,int operatorId, int packageId,int retailerId,
			 String updatedDate) {
		super();
		this.oldSublcoRate = oldSublcoRate;
		this.newSublcoRate = newSublcoRate;
		this.updatedDate = updatedDate;
		this.retailerId = retailerId;
		this.operatorId = operatorId;
		this.packageId = packageId;
		this.oldMsoAmount = oldMsoAmount;
		this.newMsoAmount = newMsoAmount;
	}

    
    
}
