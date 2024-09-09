package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="ota_log")
public class OtaLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="delivery_type")
	private String deliverytype;
	private String frequency;
	@Column(name="symbol_rate")
	private String symbolrate;
	private int qam;
	private int pid;
	@Column(name="fec_inner")
	private int fecinner;
	@Column(name="fec_outer")
	private int fecouter;
	@Column(name="log_date")
	private String logdate;
	private String model;
	@Column(name="mso_id")
	private int msoid;
	@Column(name="force_reset")
	private String forcereset;
	@Column(name="intend_id")
	private String intendid;
	private String extra1;
	private String extra2;
	private String extra3;
	private String version;

}
