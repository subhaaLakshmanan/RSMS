package com.ridsys.rsms.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.ChannelDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "AreaMst.getAllAreaListByOperatorId", query = "SELECT am.id, am.name,am.pincode, am.is_active as isactive,if(am.is_active,'Active','Deactive') as statusdisplay,COALESCE(subscriber_count.count, 0) AS subscribercount,am.operator_id as operatorid,op.operator_name as operatorname FROM area_mst AS am JOIN operator AS op ON op.Operator_ID = am.operator_id LEFT JOIN (SELECT area_id, COUNT(id) AS count  FROM  subscriber_mst WHERE operator_id = :opid GROUP BY area_id) AS subscriber_count ON am.id =subscriber_count.area_id WHERE am.operator_id = :opid GROUP BY am.id, am.name, am.pincode, am.is_active, subscriber_count.count", resultSetMapping = "Mapping.GetAreaList")
@SqlResultSetMapping(name = "Mapping.GetAreaList", classes = {
		@ConstructorResult(targetClass = AreaMstDTO.class, columns = { 
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "pincode", type = Integer.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "subscribercount", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })
@NamedNativeQuery(name = "AreaMst.getAreaById", query = "select am.id,am.name,am.pincode,if(am.is_active,'Active','Deactive') as statusdisplay,op.Operator_Name as operatorname,am.operator_id as operatorid from area_mst am,operator op where am.id=:id and am.operator_id=op.operator_id", resultSetMapping = "Mapping.GetAreaDetails")
@SqlResultSetMapping(name = "Mapping.GetAreaDetails", classes = {
		@ConstructorResult(targetClass = AreaMstDTO.class, columns = { 
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "pincode", type = Integer.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "area_mst")
public class AreaMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotNull(message = "name is must")
	private String name;
	@Column(name = "created_by")
	private int createdby;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "is_delete")
	private boolean isdelete;
	@Column(name = "is_active")
	private boolean isactive;
	@NotNull(message = "pincode is must")
	private Integer pincode;
	@Column(name = "operator_id")
	private int operatorid;
	@Column(name = "mso_id")
	private int msoid;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "retailer_id")
	private String retailerid;

	public AreaMst(String name, int operatorid, boolean isactive, String createddate) {
		super();
		this.name = name;
		this.isactive = isactive;
		this.operatorid = operatorid;
		this.createddate = createddate;
	}

	public AreaMst(String name, int pincode, boolean isactive, int operatorid, String createddate) {
		super();
		this.name = name;
		this.isactive = isactive;
		this.pincode = pincode;
		this.operatorid = operatorid;
		this.createddate = createddate;
	}

}
