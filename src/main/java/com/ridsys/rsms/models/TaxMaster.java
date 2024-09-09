package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="tax_mst",uniqueConstraints = {@UniqueConstraint(columnNames = "tax_name")})
public class TaxMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="tax_name")
	private String tax_name;
	@Column(name="percentage")
	private double percentage;
	@Column(name="tax_applicable")
	private boolean tax_applicable;
	@Column(name="created_by")
	private int created_by;
	@Column(name="updated_date")
	private String updated_date;
	@Column(name="is_delete")
	private boolean is_delete;
	@Column(name="mso_id")
	private int mso_id;
	@Column(name="tax_type")
	private String tax_type;
	

}
