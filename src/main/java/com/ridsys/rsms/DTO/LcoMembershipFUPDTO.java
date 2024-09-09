package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;

@Data
public class LcoMembershipFUPDTO {
	
	private int id;
	private String operatorname;
	private int operatorid;
	private int lcogroupid;
	private String groupname;
	private int usedcount;
	private int sharecount;
	private String usedsharecount;
	private String createddate;
	private String updateddate;
	public LcoMembershipFUPDTO(int id, String operatorname, int operatorid, int lcogroupid, String groupname,
			int usedcount, int sharecount, String usedsharecount, String createddate, String updateddate) {
		super();
		this.id = id;
		this.operatorname = operatorname;
		this.operatorid = operatorid;
		this.lcogroupid = lcogroupid;
		this.groupname = groupname;
		this.usedcount = usedcount;
		this.sharecount = sharecount;
		this.usedsharecount = usedsharecount;
		this.createddate = createddate;
		this.updateddate = updateddate;
	}
	
}
