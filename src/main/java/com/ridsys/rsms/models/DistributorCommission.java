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
@Table(name = "distributorCommission")
public class DistributorCommission {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "isactive")
	private Boolean isActive = true;

	@Column(name = "createddate")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "distributorid")
	private int distributorId = 0;

	@Column(name = "packageid")
	private int packageId = 0;

	@Column(name = "operatorid")
	private int operatorId = 0;

	@Column(name = "type")
	private Integer type = 0;

	@Column(name = "commission")
	private Double commission = 0.00;

	@Column(name = "msoamount")
	private Double msoAmount = 0.00;

	@Column(name = "updateddate")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	public DistributorCommission(int operatorId,int packageId, int distributorId,  Integer type,
			Double commission, Double msoAmount,String createdDate) {
		super();
		this.createdDate = createdDate;
		this.distributorId = distributorId;
		this.packageId = packageId;
		this.operatorId = operatorId;
		this.type = type;
		this.commission = commission;
		this.msoAmount = msoAmount;
	}
	
	
	
}
