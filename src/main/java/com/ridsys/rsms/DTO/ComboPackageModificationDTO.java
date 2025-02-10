package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class ComboPackageModificationDTO {
	private int packageid;
	private String packagename;
	private int producttype;
	private String producttypename;
	private int id;
	private String logdate;

	public ComboPackageModificationDTO(int packageid, String packagename, int producttype, String producttypename) {
		super();
		this.packageid = packageid;
		this.packagename = packagename;
		this.producttype = producttype;
		this.producttypename = producttypename;
	}

	public ComboPackageModificationDTO(int id, int packageid, String packagename, String logdate, int producttype) {
		super();
		this.id = id;
		this.packageid = packageid;
		this.packagename = packagename;
		this.logdate = logdate;
		this.producttype = producttype;
	}
}
