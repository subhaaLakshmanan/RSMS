package com.ridsys.rsms.models;

import com.ridsys.rsms.comm.Dateformat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "alacarte_history")
public class AlacarteHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "old_product_id")
	private String oldproductid;
	@Column(name = "new_product_id")
	private String newproductid;
	@Column(name = "log_date")
	private String logdate;
	@Column(name = "expiry_date")
	private String expirydate;
	private String smartcard;
	private int castype;
	private boolean isactive;
	public AlacarteHistory(String expirydate,String oldproductid,String newproductid,  String smartcard, int castype,String logdate) {
		super();
		this.newproductid = newproductid;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.smartcard = smartcard;
		this.castype = castype;
	}
	
	
}
