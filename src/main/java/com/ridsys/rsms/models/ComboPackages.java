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
@NoArgsConstructor
@AllArgsConstructor
@Table(name="combo_packages")
public class ComboPackages {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="package_name")
	private String packagename;
	@Column(name="package_id")
	private int packageid;
	@Column(name="package_type")
	private int packagetype;
	private String type;
	@Column(name="reference_id")
	private int referenceid;
	private boolean isactive;
	@Column(name="created_date")
	private String createdate;
	@Column(name="updated_date")
	private String updateddate;
	private String extra1;
	private int extra2;
	private String extra3;
	@Column(name="product_type")
	private int producttype;
	public ComboPackages(String packagename, int packageid, String type,int packagetype,int producttype,  int referenceid,
			boolean isactive, String createdate) {
		super();
		this.packagename = packagename;
		this.packageid = packageid;
		this.packagetype = packagetype;
		this.type = type;
		this.referenceid = referenceid;
		this.isactive = isactive;
		this.createdate = createdate;
		this.producttype = producttype;
	}
		
	

}
