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
@Table(name = "stb_problems")
public class StbProblems {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "name", unique = true, nullable = false, length = 255)
	private String name;

	@Column(name = "created_date", nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss")
	private String createdDate;

	@Column(name = "updateddate")
	@JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss")
	private String updatedDate;

	@Column(name = "isactive", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
	private boolean isActive;

	public StbProblems(String name, String createdDate, boolean isActive) {
		super();
		this.name = name;
		this.createdDate = createdDate;
		this.isActive = isActive;
	}
	
	
}
