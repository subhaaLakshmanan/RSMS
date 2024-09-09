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
@Table(name = "alacarte_log")
public class AlacarteLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Lob
	@Column(name = "product_id")
	private String productid;
	@Column(name = "log_date")
	private String logdate;
	@Column(name = "expiry_date")
	private String expirydate;
	private boolean isactive;
	private String smartcard;
	private int castype;
	@Column(name = "mso_id")
	private int msoid;
	@Column(name = "updated_date")
	private String udpateddate;
	public AlacarteLog(String expirydate,String productid,  String smartcard, int castype,String logdate) {
		super();
		this.productid = productid;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.smartcard = smartcard;
		this.castype = castype;
	}
	
	
}
