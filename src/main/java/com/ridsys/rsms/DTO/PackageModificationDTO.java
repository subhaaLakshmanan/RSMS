package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class PackageModificationDTO {
	private int packageid;
	private String packagelogopre;
	private String packagelogocur;
	private String channellistpre;
	private String channellistcur;
	private double channelratepre;
	private double channelratecur;
	private String updateddate;
	private String packagenamepre;
	private String packagenamecur;
	private String createddate;
	private int orderid;

}
