package com.ridsys.rsms.DTO;



import lombok.Data;

@Data
public class AlacarteDTO {
		
	private int casproductid;
	private String productname;
	private String channelname;
	private double rate;
	private int type;
	private boolean isactive;
	private int serviceid;
	private String broadcastername;
	public AlacarteDTO(int casproductid, String productname, String channelname, double rate, int type,
			boolean isactive,int serviceid,String broadcastername) {
		super();
		this.casproductid = casproductid;
		this.productname = productname;
		this.channelname = channelname;
		this.rate = rate;
		this.type = type;
		this.isactive = isactive;
		this.serviceid=serviceid;
		this.broadcastername=broadcastername;
	}
	
	
}
