package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class ChannelModificationDTO {
	
	
	private int channelid;
	private String channelnamepre;
	private String channelnamecur;
	private int serviceidpre;
	private int serviceidcur;
	private int oldproductid;
	private int newproductid;
	private double amountpre;
	private double amountcur;
	private String createddate;
	private String broadcasternamepre;
	private String broadcasternamecur;
	public ChannelModificationDTO(int channelid, String channelnamepre, String channelnamecur, int serviceidpre,
			int serviceidcur, int oldproductid, int newproductid, double amountpre, double amountcur,
			String createddate, String broadcasternamepre, String broadcasternamecur) {
		super();
		this.channelid = channelid;
		this.channelnamepre = channelnamepre;
		this.channelnamecur = channelnamecur;
		this.serviceidpre = serviceidpre;
		this.serviceidcur = serviceidcur;
		this.oldproductid = oldproductid;
		this.newproductid = newproductid;
		this.amountpre = amountpre;
		this.amountcur = amountcur;
		this.createddate = createddate;
		this.broadcasternamepre = broadcasternamepre;
		this.broadcasternamecur = broadcasternamecur;
	}
	
	
	
}
