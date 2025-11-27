package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.annotation.Generated;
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
@Table(name = "operator_update_history")
public class OperatorUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = true, name = "old_operator_id")
	private Integer oldOperatorId = 0;

	@Column(nullable = true, name = "new_operator_id")
	private Integer newOperatorId = 0;

	@Column(nullable = true, name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(nullable = true, name = "sub_id")
	private Integer subId = 0;

	@Column(nullable = true, length = 255)
	private String smartcard;

	@Column(name = "old_area_id")
	private int oldAreaId = 0;
	@Column(name = "new_area_id")
	private int newAreaId = 0;
	@Column(name = "old_street_id")
	private int oldStreetId = 0;
	@Column(name = "new_street_id")
	private int newStreetId = 0;
	
	@Column(name="created_by")
	private String createdBy;

	public OperatorUpdateHistory(Integer oldOperatorId, Integer newOperatorId, Integer subId, String smartcard,
			String updatedDate, int oldAreaId, int newAreaId, int oldStreetId, int newStreetId,String createdBy) {
		super();
		this.oldOperatorId = oldOperatorId;
		this.newOperatorId = newOperatorId;
		this.updatedDate = updatedDate;
		this.subId = subId;
		this.smartcard = smartcard;
		this.oldAreaId = oldAreaId;
		this.newAreaId = newAreaId;
		this.oldStreetId = oldStreetId;
		this.newStreetId = newStreetId;
		this.createdBy=createdBy;
	}

}
