package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class PackageModificationDTO {
	private int packageid;
	private String channellistpre;
	private String channellistcur;
	private double packageratepre;
	private double packageratecur;
	private String updateddate;
	private String packagenamepre;
	private String packagenamecur;
	private String createddate;
	private int orderid;
	private String channelnamepre;
	private String chanenlnamecur;
	private int count;
	private String removedchannels;
	private String addedchannels;
	private int casproductid;
	private int rcasproductid;

	public PackageModificationDTO(int packageid, String channellistpre, String channellistcur, double packageratepre,
			double packageratecur, String updateddate, String packagenamepre, String packagenamecur, String createddate,
			int orderid, String channelnamepre, String chanenlnamecur, int count, String removedchannels,
			String addedchannels) {
		super();
		this.packageid = packageid;
		this.channellistpre = channellistpre;
		this.channellistcur = channellistcur;
		this.packageratepre = packageratepre;
		this.packageratecur = packageratecur;
		this.updateddate = updateddate;
		this.packagenamepre = packagenamepre;
		this.packagenamecur = packagenamecur;
		this.createddate = createddate;
		this.orderid = orderid;
		this.channelnamepre = channelnamepre;
		this.chanenlnamecur = chanenlnamecur;
		this.count = count;
		this.removedchannels = removedchannels;
		this.addedchannels = addedchannels;
	}

}
