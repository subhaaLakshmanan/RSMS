package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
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
	public BulkServiceDTO(String smartcard, String packageid, String addingpackageid, String status, String createddate,String remarks
			) {
		super();
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.addingpackageid = addingpackageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
	}
public BulkServiceDTO(String smartcard,  String packagename,String addingpackageid,String packageid,  String status, String remarks,
		String createddate, String updateddate,String extenddate) {
	super();
	this.smartcard = smartcard;
	this.packageid = packageid;
	this.addingpackageid = addingpackageid;
	this.status = status;
	this.remarks = remarks;
	this.createddate = createddate;
	this.updateddate = updateddate;
	this.packagename = packagename;
	this.extenddate=extenddate;
}
		
	
}
