package com.ridsys.rsms.models;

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
@Table(name = "package_log")
public class PackageLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "sub_id")
	private int subid = 0;
	@Lob
	private String channellist;
	@Column(name = "expiry_date")
	private String expirydate;
	@Column(name = "log_date")
	private String logdate;
	private boolean isactive = true;
	@Column(name = "mso_id")
	private int msoid = 0;
	private String smartcard;
	@Column(name = "package_id")
	private int packageid = 0;
	@Column(name = "package_name")
	private String packagename;
	private int castype = 0;
	@Column(name = "updated_date")
	private String updateddate;

	public PackageLog(int packageid, String packagename, int subid, String expirydate, String channellist,
			String smartcard, int castype, String logdate) {
		super();
		this.subid = subid;
		this.channellist = channellist;
		this.expirydate = expirydate;
		this.logdate = logdate;
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.packagename = packagename;
		this.castype = castype;
	}

}
