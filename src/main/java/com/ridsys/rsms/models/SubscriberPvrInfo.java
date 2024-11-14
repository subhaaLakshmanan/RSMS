package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "subscriber_pvr_info")
public class SubscriberPvrInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "smartcard")
	private String smartcard;
	@Column(name = "pvr_support")
	private boolean pvrsupport;
	@Column(name = "hdpvr_support")
	private boolean hdpvrsupport;
	@Column(name = "hd_support")
	private boolean hdsupport;
	@Column(name = "start_date")
	private String startdate;
	@Column(name = "expiry_date")
	private String expirydate;
	private boolean isactive;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
}
