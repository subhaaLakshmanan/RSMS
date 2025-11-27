package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "addonpackage_mst")
public class AddonpackageMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "sub_id")
	private int subid = 0;
	@Column(name = "package_id")
	private int packageid = 0;
	@Column(name = "created_at")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdat;
	@Column(name = "created_by")
	private int createdby = 0;
	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expirydate;
	@Column(name = "is_active")
	private boolean isactive = true;
	@Column(name = "due_amount")
	private double dueamount = 0.00;
	@Lob
	private String addon_channellist;
	@Column(name = "mso_id")
	private int msoid = 0;
	private String smartcard;
	private int castype = 0;
	@Column(name = "is_recuring")
	private boolean isrecurring = false;

	public AddonpackageMst(int subid, int packageid, double dueamount, String expirydate, String addon_channellist,
			String smartcard, int castype, boolean isrecurring, String createdat) {
		super();
		this.subid = subid;
		this.packageid = packageid;
		this.createdat = createdat;
		this.expirydate = expirydate;
		this.dueamount = dueamount;
		this.addon_channellist = addon_channellist;
		this.smartcard = smartcard;
		this.castype = castype;
		this.isrecurring = isrecurring;
	}

}
