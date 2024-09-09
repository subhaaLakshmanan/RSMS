package com.ridsys.rsms.models;

import com.ridsys.rsms.comm.Dateformat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "subscriber_addonpackage_history")
public class SubscriberAddonPackageHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "subscriber_id")
	private int subscriberid;
	@Column(name = "updated_date")
	private String expirydate;
	@Column(name = "addon_old_package_id")
	private int addonoldpackageid;
	@Column(name = "addon_new_package_id")
	private int addonnewpackageid;
	@Column(name = "prev_date")
	private String prevdate;
	@Column(name = "mso_id")
	private int msoid;
	private String smartcard;
	private int castype;

	public SubscriberAddonPackageHistory(int subscriberid, int addonnewpackageid, int addonoldpackageid,
			String expirydate, String smartcard, int castype, String prevdate) {
		super();
		this.subscriberid = subscriberid;
		this.addonoldpackageid = addonoldpackageid;
		this.addonnewpackageid = addonnewpackageid;
		this.expirydate = expirydate;
		this.msoid = msoid;
		this.smartcard = smartcard;
		this.castype = castype;
		this.prevdate = prevdate;
	}

}
