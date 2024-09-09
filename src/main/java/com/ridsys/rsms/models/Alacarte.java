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
