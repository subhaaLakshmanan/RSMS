package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChannelDTO {
	private int channel_id;
	private String channel_name;
	private String channel_desc;
	private double channel_freq;
	private int t_id;
	private int service_id;
	private int broadcaster_rate;
	private String broadcastername;
	private String categoryname;
	private String distributorname;
	private double inr_amt;
	private String statusdisplay;
	private String channeltypename;
	private int product_id;
	private String paidstatus;
	private String created_date;
	private String channel_logo;
	private String updated_date;
	private int chancount;
	private String packagename;
	private double packagerate;
	private int subcount;
	private int categoryid;
	private int channeltypeid;
	private int pid;
	private int casproductid;
	private int broadcasterid;
	private double tax;
	private double rate;
	private double lcocommission;
	private double lcoamount;
	private double customeramount;
	private boolean isactive;
	private boolean ispaid;
	private int distributorid;
	private BigDecimal cusamount;
	private boolean ispercentage;

	public ChannelDTO(int channel_id, String channel_name, double channel_freq, String channel_desc, int t_id,
			int service_id, int broadcaster_rate, String broadcastername, String categoryname, String distributorname,
			double inr_amt, String channeltypename, String statusdisplay, String paidstatus, int product_id,
			String created_date, String channel_logo, String updated_date,boolean isactive,boolean ispaid,int broadcasterid,int categoryid,int distributorid,int channeltypeid,boolean ispercentage,BigDecimal cusamount) {
		super();
//		System.out.println("channeltypename%%%%%" + channeltypename);
		this.channel_id = channel_id;
		this.channel_name = channel_name;
		this.channel_desc = channel_desc;
		this.channel_freq = channel_freq;
		this.t_id = t_id;
		this.service_id = service_id;
		this.broadcastername = broadcastername;
		this.categoryname = categoryname;
		this.distributorname = distributorname;
		this.inr_amt = inr_amt;
		this.statusdisplay = statusdisplay;
		this.product_id = product_id;
		this.paidstatus = paidstatus;
		this.created_date = created_date;
		this.channeltypename = channeltypename;
		this.channel_logo = channel_logo;
		this.updated_date = updated_date;
		this.isactive=isactive;
		this.ispaid=ispaid;
		this.broadcasterid=broadcasterid;
		this.categoryid=categoryid;
		this.distributorid=distributorid;
		this.channeltypeid=channeltypeid;
		this.ispercentage=ispercentage;
		this.customeramount=cusamount.doubleValue();
	}
	
	
	public ChannelDTO(int channel_id, String channel_name, double channel_freq,String channel_desc, int t_id,
			int service_id,double inr_amt,  String statusdisplay,String paidstatus, int product_id, 
			String created_date, int chancount, String packagename, double packagerate, int subcount) {
		super();
//		System.out.println("channeltypename*******:" + channel_name + "&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
		this.channel_id = channel_id;
		this.channel_name = channel_name;
		this.channel_desc = channel_desc;
		this.channel_freq = channel_freq;
		this.t_id = t_id;
		this.service_id = service_id;
		this.inr_amt = inr_amt;
		this.statusdisplay = statusdisplay;
		this.product_id = product_id;
		this.paidstatus = paidstatus;
		this.created_date = created_date;
		this.chancount = chancount;
		this.packagename = packagename;
		this.packagerate = packagerate;
		this.subcount = subcount;
	}
//	public ChannelDTO(int channel_id, String channel_name, String channel_desc, double channel_freq) {
//		super();
//		System.out.println("channeltypename*******:" + channel_name + "&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
//		this.channel_id = channel_id;
//		this.channel_name = channel_name;
//		this.channel_desc = channel_desc;
//		this.channel_freq = channel_freq;
////		this.t_id = t_id;
////		this.service_id = service_id;
////		this.inr_amt = inr_amt;
////		this.statusdisplay = statusdisplay;
////		this.product_id = product_id;
////		this.paidstatus = paidstatus;
////		this.created_date = created_date;
////		this.chancount = chancount;
////		this.packagename = packagename;
////		this.packagerate = packagerate;
////		this.subcount = subcount;
//	}

	public ChannelDTO(int channel_id, String channel_name, int service_id, int product_id, double inr_amt,boolean isactive) {
		super();
		this.channel_id = channel_id;
		this.channel_name = channel_name;
		this.service_id = service_id;
		this.product_id = product_id;
		this.inr_amt = inr_amt;
		this.isactive=isactive;
		
	}

	public ChannelDTO(int channel_id, String channel_name, int service_id, int product_id, double inr_amt,
			String broadcastername) {
		super();
		this.channel_id = channel_id;
		this.channel_name = channel_name;
		this.service_id = service_id;
		this.inr_amt = inr_amt;
		this.product_id = product_id;
		this.broadcastername = broadcastername;
	}
	

	public ChannelDTO(String categoryname, String channeltypename, int categoryid, int channeltypeid, int pid,
			int channel_id, int product_id, int casproductid, int service_id, int broadcasterid, String broadcastername,
			String channel_name, double rate,double tax, double lcocommission, double customeramount, double lcoamount) {
		super();
		this.channel_id = channel_id;
		this.channel_name = channel_name;
		this.service_id = service_id;
		this.broadcastername = broadcastername;
		this.categoryname = categoryname;
		this.channeltypename = channeltypename;
		this.product_id = product_id;
		this.categoryid = categoryid;
		this.channeltypeid = channeltypeid;
		this.pid = pid;
		this.casproductid = casproductid;
		this.broadcasterid = broadcasterid;
		this.tax = tax;
		this.rate = rate;
		this.lcocommission = lcocommission;
		this.lcoamount = lcoamount;
		this.customeramount = customeramount;
	}

}
