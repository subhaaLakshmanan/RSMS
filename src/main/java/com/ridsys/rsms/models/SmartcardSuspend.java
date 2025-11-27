package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "smartcard_suspend")
public class SmartcardSuspend {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "smartcard")
	private String smartcard;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createddate;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updateddate;

	@Column(name = "issuspend")
	private Boolean issuspend = true; // Use Boolean for tinyint(1)

	@Column(name = "castype")
	private Integer castype = 0; // Use Integer for nullable fields

	@Column(name = "package_id")
	private Integer packageid=0; // Use Integer for nullable fields

	@Column(name = "sub_id")
	private Integer subid = 0; // Use Integer for nullable fields

	@Column(name = "ip")
	private String ip;

	@Column(name = "suspended_by")
	private String suspendedby;

	@Column(name = "resume_by")
	private String resumeby;

	@Column(name = "remarks")
	private String remarks;

	@Column(name = "extra1")
	private String extra1;

	@Column(name = "extra2")
	private String extra2;

	@Column(name = "extra3")
	private String extra3;

	@Column(name = "day_per_view")
	private double dayperview = 0.00; // Use Integer for nullable fields

	@Column(name = "card_balance")
	private Double cardbalance = 0.00; // Use Double for card balance

	@Column(name = "product_list")
	private String productlist;

	@Column(name = "remaining_days")
	private Integer remainingdays = 0; // Use Integer for nullable fields

	public SmartcardSuspend(String smartcard, String createddate, boolean issuspend, int castype, int subid, String ip,
			String suspendedby, String remarks, int remainingdays, double cardbalance, double dayperview,
			String productlist,int packageid) {
		super();
		this.smartcard = smartcard;
		this.createddate = createddate;
		this.issuspend = issuspend;
		this.castype = castype;
		this.subid = subid;
		this.ip = ip;
		this.suspendedby = suspendedby;
		this.remarks = remarks;
		this.remainingdays = remainingdays;
		this.cardbalance = cardbalance;
		this.dayperview = dayperview;
		this.productlist = productlist;
		this.packageid=packageid;
	}
}
