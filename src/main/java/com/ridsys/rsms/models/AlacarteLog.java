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
@Table(name = "alacarte_log")
public class AlacarteLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Lob
	@Column(name = "product_id")
	private String productid;
	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expirydate;
	private boolean isactive=true;
	private String smartcard;
	private int castype=0;
	@Column(name = "mso_id")
	private int msoid=0;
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
