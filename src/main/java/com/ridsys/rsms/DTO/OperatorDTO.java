package com.ridsys.rsms.DTO;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.NonFinal;

@Data
@NoArgsConstructor
public class OperatorDTO {

	private int operatorid;
	@NotBlank(message = "operator name not empty")
	private String operatorname;
	@NotBlank(message = "Address not empty")
	private String address;
	@NotBlank(message = "Area not empty")
	private String area;
	@NotBlank(message = "State not empty")
	private String state;
	@NotNull(message = "Pincode not empty")
	private String pincode;
	@NotNull(message = "Contact number empty")
	@Column(length = 10)
	private String contactnumber1;
	@NotBlank(message = "Mail not empty")
	@Email(message = "mail should be valid format")
	private String mail;
	@NotBlank(message = "name header not empty")
	@Size(min = 2, max = 4, message = "name header size should be 3 or 4")
	private String nameheader;
	@NotNull(message = "lcobusinessid not empty")
	private Integer lcobusinessid;
	@NotNull(message = "payment id not empty")
	private Integer paymentid;
	private String businessname;
	@NotBlank(message = "userid not empty")
	private String userid;
	@NotBlank(message = "password not empty")
	private String password;
	private String isactive;
	private double balance;
	private boolean isonlinepayment;
	private boolean enableforce;
	private boolean sublcorecharge;
	private int connectioncount;
	private int activecount;
	private int expiredcount;
	private int newcount;
	private int blockcount;
	private int boxinhand;
	private int totalbox;
	private String role;
	private String username;
	private boolean islabel;
	private boolean offlinepaymentsublco;
	private boolean walletshare;
	private boolean bulk;
	private boolean recurring;
	private boolean iscancel;
	private boolean fullrefund;
	private boolean isridpay;
	private boolean plan;
	private boolean date;
	private boolean datetodate;
	private boolean subscriberlock;
	private String lcogroupupdateddate;
	private int lcogroupid;
	private boolean ischat;
	private boolean isremote;
	private boolean isdateadjust;
	private boolean issuspend;
	private boolean iscollection;
	private boolean ishybrid=false;
			
	

	public OperatorDTO(int operatorid, String operatorname, String address, String area, String state, String pincode,
			String contactnumber1, String mail, String nameheader, String business_name, String userid, String password,
			String isactive) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.address = address;
		this.area = area;
		this.address = address;
		this.state = state;
		this.pincode = pincode;
		this.state = state;
		this.contactnumber1 = contactnumber1;
		this.mail = mail;
		this.nameheader = nameheader;
		this.businessname = business_name;
		this.userid = userid;
		this.password = password;
		this.isactive = isactive;

	}
	

	public OperatorDTO(int operatorid,String operatorname,String address,String area,String state)
	{
		this.operatorid=operatorid;
		this.operatorname=operatorname;
		this.address=address;
		this.area=area;
		this.state=state;
	}
	
//	public OperatorDTO(int operatorid, String operatorname, String area, double balance, String state,
//			String contactnumber1, String userid, String password, boolean isonlinepayment, boolean enableforce,
//			boolean sublcorecharge, String businessname, int connectioncount, int activecount, int expiredcount,
//			int newcount, int blockcount, int boxinhand, int totalbox,String address,String pincode,String mail,int lcobusinessid,String nameheader,int paymentid,
//			boolean islabel,boolean offlinepaymentsublco,boolean walletshare,boolean bulk,boolean recurring,boolean iscancel,boolean fullrefund,boolean isridpay,boolean plan,boolean date,
//			boolean datetodate,boolean subscriberlock,boolean isactive) {
//		super();
//		System.out.println("operatorid:"+operatorid+"pincode:"+pincode);
//		this.operatorid = operatorid;
//		this.operatorname = operatorname;
//		this.area = area;
//		this.state = state;
//		this.contactnumber1 = contactnumber1;
//		this.businessname = businessname;
//		this.userid = userid;
//		this.password = password;
//		this.balance = balance;
//		this.isonlinepayment = isonlinepayment;
//		this.enableforce = enableforce;
//		this.sublcorecharge = sublcorecharge;
//		this.connectioncount = connectioncount;
//		this.activecount = activecount;
//		this.expiredcount = expiredcount;
//		this.newcount = newcount;
//		this.blockcount = blockcount;
//		this.boxinhand = boxinhand;
//		this.totalbox = totalbox;
//		this.address=address;
//		this.state=state;
//		this.pincode=pincode;
//		this.mail=mail;
//		this.lcobusinessid=lcobusinessid;
//		this.nameheader=nameheader;
//		this.paymentid=paymentid;
//		this.islabel=islabel;
//		this.offlinepaymentsublco=offlinepaymentsublco;
//		this.walletshare=walletshare;
//		this.bulk=bulk;
//		this.recurring=recurring;
//		this.iscancel=iscancel;
//		this.fullrefund=fullrefund;
//		this.isridpay=isridpay;
//		this.plan=plan;
//		this.date=date;
//		this.datetodate=datetodate;
//		this.subscriberlock=subscriberlock;
//		this.isactive=isactive;
//		
//	}

	public OperatorDTO(int operatorid, String operatorname, String area, double balance,String contactnumber1,String userid,String password,boolean isonlinepayment,boolean enableforce,boolean sublcorecharge,
			String businessname,int connectioncount,int activecount,int expiredcount,int newcount,int blockcount,int boxinhand,int totalbox,String address,String state,String pincode,String mail,int lcobusinessid,
			String nameheader,int paymentid,boolean islabel,boolean offlinepaymentsublco,boolean walletshare,boolean bulk,boolean recurring,boolean iscancel,boolean fullrefund,boolean isridpay,
			boolean plan,boolean date,boolean datetodate,boolean subscriberlock,String isactive,boolean ischat,boolean isremote,boolean isdateadjust,boolean issuspend,boolean iscollection) {
		super();
//		System.out.println("operatorid:"+operatorid+"boxinhand:"+boxinhand+"totalbox:"+totalbox+"connectioncount:"+connectioncount);
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.area = area;
//		this.state = state;
		this.contactnumber1 = contactnumber1;
		this.userid = userid;
		this.password = password;
		this.balance = balance;
		this.isonlinepayment = isonlinepayment;
		this.enableforce = enableforce;
		this.sublcorecharge = sublcorecharge;
		this.businessname = businessname;
		this.connectioncount = connectioncount;
		this.activecount = activecount;
		this.expiredcount = expiredcount;
		this.newcount = newcount;
		this.blockcount = blockcount;
		this.boxinhand = boxinhand;
		this.totalbox = totalbox;
		this.address=address;
		this.state=state;
		this.pincode=pincode;
		this.mail=mail;
		this.lcobusinessid=lcobusinessid;
		this.nameheader=nameheader;
		this.paymentid=paymentid;
		this.islabel=islabel;
		this.offlinepaymentsublco=offlinepaymentsublco;
		this.walletshare=walletshare;
		this.bulk=bulk;
		this.recurring=recurring;
		this.iscancel=iscancel;
		this.fullrefund=fullrefund;
		this.isridpay=isridpay;
		this.plan=plan;
		this.date=date;
		this.datetodate=datetodate;
		this.subscriberlock=subscriberlock;
		this.isactive=isactive;
		this.ischat=ischat;
		this.isremote=isremote;
		this.isdateadjust=isdateadjust;
		this.issuspend=issuspend;
		this.iscollection=iscollection;
		
	}
	public OperatorDTO(int operatorid, String operatorname,
			int lcogroupid, String lcogroupupdateddate) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.lcogroupupdateddate = lcogroupupdateddate;
		this.lcogroupid = lcogroupid;
	}

	
	
}
