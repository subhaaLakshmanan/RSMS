package com.ridsys.rsms.models;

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
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "alacarte")
public class Alacarte {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Lob
	@Column(name = "channel_id")
	private int channelid;
	@Column(name = "created_at")
	private String createdat;
	@Column(name = "expiry_date")
	private String expirydate;
	private int castype;
	@Column(name = "is_active")
	private boolean isactive;
	@Column(name = "mso_id")
	private int msoid;
	private String smartcard;
	@Column(name = "is_recuring")
	private boolean isrecurring;
	public Alacarte(int channelid, String smartcard,boolean isactive, String expirydate, int castype, boolean isrecurring,String createdat
			) {
		super();
		this.channelid = channelid;
		this.createdat = createdat;
		this.expirydate = expirydate;
		this.castype = castype;
		this.isactive = isactive;
		this.smartcard = smartcard;
		this.isrecurring = isrecurring;
	}
	
	
}
