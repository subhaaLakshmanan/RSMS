package com.ridsys.rsms.DTO;

import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Operator_permissionDTO {

	private String paymentgateway;
	@NotNull(message = "islabel not empty")
	private Boolean islabel;
	@NotNull(message = "onlinepaymentstatus not empty")
	private Boolean onlinepaymentstatus;
	@NotNull(message = "offlinepaymentsublco not empty")
	private Boolean offlinepaymentsublco;
	@NotNull(message = "enable force not empty")
	private Boolean enableforce;
	@NotNull(message = "walletshare not empty")
	private Boolean walletshare;
	@NotNull(message = "bulk not empty")
	private Boolean bulk;
	@NotNull(message = "isrecurring not empty")
	private Boolean recurring;
	@NotNull(message = "iscancel not empty")
	private Boolean iscancel;
	@NotNull(message = "fullrefund not empty")
	private Boolean fullrefund;
	@NotNull(message = "isridpay not empty")
	private Boolean isridpay;
	@NotNull(message = "plan not empty")
	private Boolean plan;
	@NotNull(message = "date not empty")
	private Boolean date;
	@NotNull(message = "date to date not empty")
	private Boolean datetodate;
	@NotNull(message = "subscriber lock not empty")
	private Boolean subscriberlock;
	@NotNull(message = "isactive not empty")
	private Boolean isactive;
	@NotNull(message = "operator id not empty")
	private Integer operatorid;
	@NotNull(message = "is remote is must")
	private Boolean isremote;
	@NotNull(message = "is chat is must")
	private Boolean ischat;
	@NotNull(message = "is date adjust is must")
	private Boolean isdateadjust;
	@NotNull(message = "role is not empty")
	@NotNull(message = "is suspend is must")
	private Boolean issuspend;
	@NotNull(message = "is_collection is must")
	private Boolean iscollection;
	private String role;
	@NotNull(message = "username is not empty")
	private String username;

	public Operator_permissionDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Operator_permissionDTO(int operatorid, String paymentgateway, boolean islabel, boolean onlinepaymentstatus,
			boolean offlinepaymentsublco, boolean enableforce, boolean walletshare, boolean bulk, boolean recurring,
			boolean iscancel, boolean fullrefund, boolean isridpay, boolean plan, boolean date, boolean datetodate,
			boolean subscriberlock, boolean isactive) {
		super();
		this.operatorid = operatorid;
		this.paymentgateway = paymentgateway;
		this.islabel = islabel;
		this.onlinepaymentstatus = onlinepaymentstatus;
		this.offlinepaymentsublco = offlinepaymentsublco;
		this.enableforce = enableforce;
		this.walletshare = walletshare;
		this.bulk = bulk;
		this.recurring = recurring;
		this.iscancel = iscancel;
		this.fullrefund = fullrefund;
		this.isridpay = isridpay;
		this.plan = plan;
		this.date = date;
		this.datetodate = datetodate;
		this.subscriberlock = subscriberlock;
		this.isactive = isactive;

	}

}
