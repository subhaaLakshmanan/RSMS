package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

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
	private Boolean isDelete;

	@Column(name = "is_active")
	private Boolean isActive;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "operator_id")
	private Integer operatorId;

	@Column(name = "package_id")
	private Integer packageId;

	@Column(name = "retailer_id")
	private Integer retailerId;

	@Column(name = "type")
	private Integer type;

	@Column(name = "sublco_rate")
	private Double sublcoRate;

	@Column(name = "mso_amount")
	private Double msoAmount;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "isgst")
	private Boolean isgst;

}
