package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.comm.Dateformat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sublco_rate")
public class SubLcoRate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "is_delete")
	private Boolean isDelete = false;

	@Column(name = "is_active")
	private Boolean isActive = true;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "operator_id")
	private Integer operatorId;

	@Column(name = "package_id")
	private Integer packageId = 0;

	@Column(name = "retailer_id")
	private Integer retailerId = 0;

	@Column(name = "type")
	private Integer type = 0;

	@Column(name = "sublco_rate")
	private Double sublcoRate = 0.00;

	@Column(name = "mso_amount")
	private Double msoAmount = 0.00;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "isgst")
	private Boolean isgst = false;

	public SubLcoRate(  Integer operatorId, Integer retailerId,Integer packageId,
			 Integer type, Double sublcoRate, Boolean isgst,Double msoAmount,String createdDate,Boolean isDelete, Boolean isActive) {
		super();
		this.isDelete = isDelete;
		this.isActive = isActive;
		this.createdDate = createdDate;
		this.operatorId = operatorId;
		this.packageId = packageId;
		this.retailerId = retailerId;
		this.type = type;
		this.sublcoRate = sublcoRate;
		this.msoAmount = msoAmount;
		this.isgst = isgst;
	}
	
	
	
	

}
