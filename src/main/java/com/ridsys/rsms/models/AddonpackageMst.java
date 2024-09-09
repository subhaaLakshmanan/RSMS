package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="addonpackage_mst")
public class AddonpackageMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="sub_id")
	private int subid;
	@Column(name="package_id")
	private int packageid;
	@Column(name="careated_at")
	private String createdat;
	@Column(name="created_by")
	private int createdby;
	@Column(name="expiry_date")
	private String expirydate;
	@Column(name="is_active")
	private boolean isactive;
	@Column(name="due_amount")
	private double dueamount;
	@Lob
	private String addon_channellist;
	@Column(name="mso_id")
	private int msoid;
	private String smartcard;
	private int castype;
	@Column(name="is_recuring")
	private boolean isrecurring;
	public AddonpackageMst(int subid, int packageid,double dueamount,String expirydate, String addon_channellist, String smartcard,  int castype, boolean isrecurring,String createdat
			) {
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
