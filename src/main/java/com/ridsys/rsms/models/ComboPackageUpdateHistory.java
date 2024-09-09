package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="combopackage_update_history")
public class ComboPackageUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="package_id")
	private int packageid;
	@Column(name="package_type")
	private int packagetype;
	private String type;
	@Column(name="old_reference_id")
	private String oldreferenceid;
	@Column(name="isactive_new")
	private boolean isactivenew;
	@Column(name="isactive_old")
	private boolean isactiveold;
	@Column(name="log_date")
	private String logdate;
	@Column(name="combopackage_id")
	private int combopackageid;
	private String extra1;
	@Column(name="new_reference_id")
	private String newreferenceid;
	@Column(name="product_type")
	private int producttype;
	@Column(name="package_name")
	private String packagename;
	public ComboPackageUpdateHistory(int packageid,String packagename,int packagetype,int producttype,String newreferenceid,String type, String logdate 
			 ) {
		super();
		this.packageid = packageid;
		this.packagetype = packagetype;
		this.logdate = logdate;
		this.newreferenceid = newreferenceid;
		this.producttype = producttype;
		this.packagename = packagename;
		this.type=type;
	}

}
