package com.ridsys.rsms.models;

import com.ridsys.rsms.comm.Dateformat;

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
@Table(name = "addonpackage_log")
public class AddonpackageLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "sub_id")
	private int subid;
	@Column(name = "addon_package_id")
	private int addonpackageid;
	@Lob
	private String channellist;
	@Column(name = "log_date")
	private String logdate;
	@Column(name = "expiry_date")
	private String expirydate;
	private boolean isactive;
	@Column(name = "mso_id")
	private int msoid;
	private String smartcard;
	@Column(name = "addonpackage_name")
	private String addonpackagename;
	private int castype;
	@Column(name = "udpated_date")
	private String updateddate;
	public AddonpackageLog(int subid, int addonpackageid, String expirydate, String channellist,boolean isactive, String smartcard, String addonpackagename, int castype, String logdate
			) {
		super();
		this.subid = subid;
		this.addonpackageid = addonpackageid;
		this.channellist = channellist;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.isactive = isactive;
		this.smartcard = smartcard;
		this.addonpackagename = addonpackagename;
		this.castype = castype;
	}
	
	
}
