package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.comm.Dateformat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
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
	private int subid=0;
	@Column(name = "addon_package_id")
	private int addonpackageid=0;
	@Lob
	private String channellist;
	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expirydate;
	private boolean isactive=true;
	@Column(name = "mso_id")
	private int msoid=0;
	private String smartcard;
	@Column(name = "addonpackage_name")
	private String addonpackagename;
	private int castype=0;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
