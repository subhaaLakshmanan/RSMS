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
@Table(name = "package_log")
public class PackageLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "sub_id")
	private int subid;
	@Lob
	private String channellist;
	@Column(name = "expiry_date")
	private String expirydate;
	@Column(name = "log_date")
	private String logdate;
	private boolean isactive;
	@Column(name = "mso_id")
	private int msoid;
	private String smartcard;
	@Column(name = "package_id")
	private int packageid;
	@Column(name = "package_name")
	private String packagename;
	private int castype;
	@Column(name = "updated_date")
	private String updateddate;
	public PackageLog(int packageid,String packagename,int subid, String expirydate,String channellist, String smartcard, 
			 int castype,String logdate) {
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
