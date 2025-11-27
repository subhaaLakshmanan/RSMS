package com.ridsys.rsms.DTO;

import java.util.List;

import javax.persistence.ColumnResult;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.ridsys.rsms.models.channel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddonPackDTO {

	private int id;
	private String addonpackagename;
	private double rate=0.00;
	private double tax=0.00;
	private String broadcastername;
	private String addonchannellist;
	private List<channel> addonchannelname;
	private int count = 0;
	private double customeramount=0.00;
	private double lcoamount;
	
	private boolean isactive;
	
	private int casproductid;
	
	private List<ChannelDTO> channellist;
	
	

	public AddonPackDTO(int id, String addonpackagename, double rate, double tax, String broadcastername,
			String addonchannellist, double customeramount,int casproductid) {
		super();
		this.id = id;
		this.addonpackagename = addonpackagename;
		this.rate = rate;
		this.tax = tax;
		this.broadcastername = broadcastername;
		this.addonchannellist = addonchannellist;
		this.customeramount = customeramount;
		this.casproductid=casproductid;
	}

	public AddonPackDTO(int casproductid, String addonpackagename, String addonchannellist, boolean isactive,String broadcastername) {
		super();
		this.addonpackagename = addonpackagename;
		this.addonchannellist = addonchannellist;
		this.isactive = isactive;
		this.casproductid = casproductid;
		this.broadcastername=broadcastername;
		
	}
	public AddonPackDTO(int id, String addonpackagename, double rate, double tax, String broadcastername,
			String addonchannellist, double customeramount,double lcoamount) {
		super();
		this.id = id;
		this.addonpackagename = addonpackagename;
		this.rate = rate;
		this.tax = tax;
		this.broadcastername = broadcastername;
		this.addonchannellist = addonchannellist;
		this.customeramount = customeramount;
		this.lcoamount=lcoamount;
	}

}
