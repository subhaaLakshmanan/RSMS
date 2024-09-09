package com.ridsys.rsms.models;

import org.springframework.data.repository.cdi.Eager;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="package_plan",uniqueConstraints = {@UniqueConstraint(columnNames = "plan_name")})
public class PackagePlan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="plan_name")
	private String planname;
	private int days;
	@Column(name="created_date")
	private String createddate;
	@Column(name="updated_date")
	private String updateddate;
	private boolean isactive;
	private boolean isdefaultplan;
	

}
