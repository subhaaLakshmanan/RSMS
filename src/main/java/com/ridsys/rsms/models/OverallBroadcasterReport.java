package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "overall_broadcaster_report")
public class OverallBroadcasterReport {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "product_name", length = 100)
	private String productName;

	@Column(name = "package_id")
	private Integer packageId;

	@Column(name = "reference_id")
	private Integer referenceId;

	@Column(name = "product_id")
	private Integer productId;

	@Column(name = "broadcaster_id")
	private Integer broadcasterId;

	@Column(name = "type")
	private Integer type;

	@Column(name = "castype")
	private Integer castype;

	@Column(name = "date")
	private Integer date;

	@Column(name = "week", length = 11)
	private String week;

	@Column(name = "month")
	private Integer month;

	@Column(name = "year")
	private Integer year;

	@Column(name = "w1")
	private Integer w1;

	@Column(name = "w2")
	private Integer w2;

	@Column(name = "w3")
	private Integer w3;

	@Column(name = "w4")
	private Integer w4;

	@Column(name = "avg")
	private Integer avg;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")

	private String createdDate;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;
}
