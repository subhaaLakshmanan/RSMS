package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class LcoModelwiseActiveSubCountDTO {
	private int operatorid;
	private String operatorname;
	private Long mobileno;
	private String areaname;
	private int lcoend;
	private int subscriberend;
	private int active;
	private int expiry;
	private int total;
	
	
	public LcoModelwiseActiveSubCountDTO(int operatorid, String operatorname, Long mobileno, String areaname,
			int total,int lcoend, int subscriberend, int active, int expiry) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.mobileno = mobileno;
		this.areaname = areaname;
		this.total = total;
		this.lcoend = lcoend;
		this.subscriberend = subscriberend;
		this.active = active;
		this.expiry = expiry;
	}
}
