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
@Table(name = "stb_model")
public class StbModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment primary key
	private Long id;

	@Column(name = "model", length = 255, nullable = true)
	private String model;

	@Column(name = "model_no", nullable = false, columnDefinition = "int default 0")
	private Integer modelNo = 0;

	@Column(name = "mrp", nullable = false, columnDefinition = "double default 0")
	private Double mrp = 0.0;

	@Column(name = "is_active", nullable = false, columnDefinition = "tinyint default 1")
	private Boolean isActive = true;

	@Column(name = "created_date", nullable = true)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "updated_date", nullable = true)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	public StbModel(String model, Integer modelNo, Double mrp, Boolean isActive, String createdDate) {
		super();
		this.model = model;
		this.modelNo = modelNo;
		this.mrp = mrp;
		this.isActive = isActive;
		this.createdDate = createdDate;
	}
	
	
	
}
