package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "combo_packages")
public class ComboPackages {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "package_name")
	private String packagename;
	@Column(name = "package_id")
	private int packageid = 0;
	@Column(name = "package_type")
	private int packagetype = 0;
	private String type;
	@Column(name = "reference_id")
	private int referenceid = 0;
	private boolean isactive = true;
	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdate;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updateddate;
	private String extra1;
	private int extra2 = 0;
	private String extra3;
	@Column(name = "product_type")
	private int producttype = 0;

	public ComboPackages(String packagename, int packageid, String type, int packagetype, int producttype,
			int referenceid, boolean isactive, String createdate) {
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
