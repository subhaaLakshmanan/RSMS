package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;
import lombok.Data;

@Data
public class BulkServiceDTO {
//	private int id;
	private String smartcard;
	private String packageid;
	private String addingpackageid;
	private String status;
	private String remarks;
	private String createddate;
	private String updateddate;
	private String packagename;
//	private int packagetype;
	private String extenddate;
//	private int operatorid;
//	private int useragent;

	private String expirydate;
	private int days;
	private String operatorname;
	private String oldpackagename;
	private String lcoid;

	public BulkServiceDTO(String smartcard, String packageid, String addingpackageid, String status, String createddate,
			String remarks, String packagename, String expirydate, int days, String operatorname) {
		super();
		System.out.println("operatorname****************:" + operatorname);
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.addingpackageid = addingpackageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
		this.packagename = packagename;
		this.expirydate = expirydate;
		this.days = days;
		this.operatorname = operatorname;

	}

	public BulkServiceDTO(String smartcard, String packagename, String addingpackageid, String packageid, String status,
			String remarks, String createddate, String updateddate, String extenddate) {
		super();
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.addingpackageid = addingpackageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
		this.updateddate = updateddate;
		this.packagename = packagename;
		this.extenddate = extenddate;
	}

	public BulkServiceDTO(String smartcard, String packagename, String addingpackageid, String packageid, String status,
			String remarks, String createddate, String updateddate, String extenddate, int days,String oldpackagename) {
		super();
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.addingpackageid = addingpackageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
		this.updateddate = updateddate;
		this.packagename = packagename;
		this.extenddate = extenddate;
		this.days = days;
		this.oldpackagename=oldpackagename;
	}
	public BulkServiceDTO(String smartcard, String lcoid, String addingpackageid, String status, String createddate,
			String remarks) {
		super();
		System.out.println("operatorname****************:" + operatorname);
		this.smartcard = smartcard;
		this.lcoid = lcoid;
		this.addingpackageid = addingpackageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
	
	}
}
