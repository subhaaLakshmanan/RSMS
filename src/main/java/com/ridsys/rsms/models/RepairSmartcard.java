package com.ridsys.rsms.models;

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
@Table(name = "repair_smartcard")
public class RepairSmartcard {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String smartcard;
	@Column(name = "box_id")
	private String boxid;
	@Column(name = "replaced_smartcard")
	private String replacesmartcard;
	@Column(name = "replaced_box_id")
	private String replaceboxid;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	private String remarks;
	@Column(name = "operator_id")
	private int operatorid = 0;
	private boolean isactive = true;

	public RepairSmartcard(String smartcard, String boxid, int operatorid, String remarks, String createddate) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.createddate = createddate;
		this.remarks = remarks;
		this.operatorid = operatorid;
	}

}
