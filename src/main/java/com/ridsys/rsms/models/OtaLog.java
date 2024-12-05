package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "ota_log")
public class OtaLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "delivery_type")
	private String deliverytype;
	private String frequency;
	@Column(name = "symbol_rate")
	private String symbolrate;
	private int qam = 0;
	private int pid = 0;
	@Column(name = "fec_inner")
	private int fecinner = 0;
	@Column(name = "fec_outer")
	private int fecouter = 0;
	@Column(name = "log_date")
	private String logdate;
	private String model;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Column(name = "force_reset")
	private String forcereset;
	@Column(name = "intend_id")
	private String intendid;
	private String extra1;
	private String extra2;
	private String extra3;
	private String version;

}
