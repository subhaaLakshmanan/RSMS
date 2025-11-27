package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Entity
@Data
@Table(name = "service_log")

public class ServiceLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "service_type", nullable = false)
	private int serviceType;

	@Column(name = "intend_to", length = 20)
	private String intendTo;

	@Column(name = "service_id", nullable = false, length = 255)
	private String serviceId;

	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logDate;

	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")

	private String expiryDate;

	@Column(name = "mso_id")
	private Integer msoId = 0;

	@Column(name = "reference_number", length = 255)
	private String referenceNumber;

	@Column(name = "remarks", length = 255)
	private String remarks;

	@Column(name = "action", length = 255)
	private String action;

	@Column(name = "xml", columnDefinition = "TEXT")
	private String xml;

	@Column(name = "castype")
	private Integer casType = 0;

	@Column(name = "operator_id")
	private Integer operatorId = 0;

	@Column(name = "dispatch")
	private String dispatch;
	
	@Column(name = "dispatchdate")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String dispatchdate;
	
	@Column(name = "dispatcher")
	private String dispatcher="0";

	@Column(name = "open_remarks")
	private String openremarks;
}
