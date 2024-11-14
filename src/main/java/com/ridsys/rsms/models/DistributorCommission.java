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
	private Boolean isActive;

	@Column(name = "createddate")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "distributorid")
	private int distributorId;

	@Column(name = "packageid")
	private int packageId;

	@Column(name = "operatorid")
	private int operatorId;

	@Column(name = "type")
	private Integer type;

	@Column(name = "commission")
	private Double commission;

	@Column(name = "msoamount")
	private Double msoAmount;

	@Column(name = "updateddate")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;
}
