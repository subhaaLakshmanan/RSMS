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
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "subscriber_package_history")
public class SubscriberPackageHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "subscriber_id")
	private int subscriberid;
	@Column(name = "expiry_date")
	private String expirydate;
	@Column(name = "old_package_id")
	private int oldpackageid;
	@Column(name = "new_package_id")
	private int newpackageid;
	@Column(name = "created_date")
	private String createdate;
	@Column(name = "mso_id")
	private int msoid;
	private boolean isactive;
	private String smartcard;
	private int castype;

	public SubscriberPackageHistory(int subscriberid, int oldpackageid, int newpackageid, int castype, String smartcard,
			String createdate, String expirydate) {
		super();
		this.subscriberid = subscriberid;
		this.oldpackageid = oldpackageid;
		this.newpackageid = newpackageid;
		this.createdate = createdate;
		this.smartcard = smartcard;
		this.castype = castype;
		this.expirydate = expirydate;
	}

}
