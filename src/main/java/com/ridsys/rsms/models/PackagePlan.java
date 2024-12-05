package com.ridsys.rsms.models;

import org.springframework.data.repository.cdi.Eager;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "package_plan", uniqueConstraints = { @UniqueConstraint(columnNames = "plan_name") })
public class PackagePlan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "plan_name")
	private String planname;
	private int days = 0;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	private boolean isactive = true;
	private boolean isdefaultplan = false;

	public PackagePlan(String planname, int days, boolean isactive, String createddate, boolean isdefaultplan) {
		super();
		this.planname = planname;
		this.days = days;
		this.createddate = createddate;
		this.isactive = isactive;
		this.isdefaultplan = isdefaultplan;
	}

}
