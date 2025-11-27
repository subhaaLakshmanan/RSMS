package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "smartcard_update_history")
public class SmartCardUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "old_smartcard", length = 20)
	private String oldSmartCard;

	@Column(name = "new_smartcard", length = 20)
	private String newSmartCard;

	@Column(name = "box_id", length = 255)
	private String boxId;

	@Column(name = "customerid", length = 255)
	private String customerId;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "sub_id")
	private Integer subId = 0;

	public SmartCardUpdateHistory(String oldSmartCard, String newSmartCard, String boxId, String updatedDate,
			Integer subId) {
		super();
//		System.out.println("*****" + oldSmartCard + "newsmartcard" + newSmartCard);
		this.oldSmartCard = oldSmartCard;
		this.newSmartCard = newSmartCard;
		this.boxId = boxId;
		this.updatedDate = updatedDate;
		this.subId = subId;
	}

}
