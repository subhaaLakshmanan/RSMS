package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.smartcardboxidchangeDTO;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;

@NamedNativeQuery(name="BoxUpdateHistory.getBoxidList",query = "select smartcard as smartcardorboxid,old_boxid as oldsmorbox,new_boxid as newsmorbox,updated_date as updateddate,sub_id as subid from box_update_history order by id desc limit 10", resultSetMapping = "Mapping.getsmartcadboxiddetails")
@NamedNativeQuery(name="BoxUpdateHistory.getSmartcardList",query = "select box_id as smartcardorboxid,old_smartcard as oldsmorbox,new_smartcard as newsmorbox,updated_date as updateddate,sub_id as subid from smartcard_update_history order by id desc limit 10", resultSetMapping = "Mapping.getsmartcadboxiddetails")
@SqlResultSetMapping(name = "Mapping.getsmartcadboxiddetails", classes = {
		@ConstructorResult(targetClass = smartcardboxidchangeDTO.class, columns = {
				@ColumnResult(name = "smartcardorboxid", type = String.class),
				@ColumnResult(name = "oldsmorbox", type = String.class),
				@ColumnResult(name = "newsmorbox", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				
		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "box_update_history")
public class BoxUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "old_boxid")
	private String oldBoxId;

	@Column(name = "new_boxid")
	private String newBoxId;

	@Column(name = "smartcard")
	private String smartCard;

	@Column(name = "customerid")
	private String customerId;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "sub_id")
	private Integer subId=0; // Use Integer for nullable fields

}
