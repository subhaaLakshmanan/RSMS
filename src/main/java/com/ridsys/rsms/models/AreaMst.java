package com.ridsys.rsms.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.ChannelDTO;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedNativeQuery;
import javax.persistence.OneToOne;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "AreaMst.getAllAreaListByOperatorId", query = "SELECT am.id, am.name,am.pincode, am.is_active as isactive,if(am.is_delete,'Deactive','Active') as statusdisplay,COALESCE(subscriber_count.count, 0) AS subscribercount,am.operator_id as operatorid,op.operator_name as operatorname,am.is_delete as isdelete FROM area_mst AS am JOIN operator AS op ON op.Operator_ID = am.operator_id LEFT JOIN (SELECT area_id, COUNT(id) AS count  FROM  subscriber_mst WHERE operator_id = :opid GROUP BY area_id) AS subscriber_count ON am.id =subscriber_count.area_id WHERE am.operator_id = :opid GROUP BY am.id, am.name, am.pincode, am.is_active, subscriber_count.count order by am.id desc", resultSetMapping = "Mapping.GetAreaList")
@SqlResultSetMapping(name = "Mapping.GetAreaList", classes = {
		@ConstructorResult(targetClass = AreaMstDTO.class, columns = { 
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "pincode", type = Integer.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "subscribercount", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name="isdelete",type = Boolean.class)

		}) })
@NamedNativeQuery(name = "AreaMst.getAreaById", query = "select am.id,am.name,am.pincode,if(am.is_delete,'Deactive','Active') as statusdisplay,op.Operator_Name as operatorname,am.operator_id as operatorid from area_mst am,operator op where am.id=:id and am.operator_id=op.operator_id", resultSetMapping = "Mapping.GetAreaDetails")
@SqlResultSetMapping(name = "Mapping.GetAreaDetails", classes = {
		@ConstructorResult(targetClass = AreaMstDTO.class, columns = { @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "pincode", type = Integer.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),

		}) })

@NamedNativeQuery(name = "AreaMst.getAreaListbyOperatorId", query = "select id,operator_id as operatorid,name,if(is_delete,'Deactive','Active') as statusdisplay,pincode,is_delete as isdelete from area_mst where operator_id=:operatorid and is_delete=false order by name", resultSetMapping = "Mapping.GetAllAreaList")
//@NamedNativeQuery(name = "AreaMst.getAreaListbyOperatorIdArealistNot", query = "select id,operator_id as operatorid,name,if(is_delete,'Deactive','Active') as statusdisplay,pincode,is_delete as isdelete from area_mst where id not in (:arealist) and operator_id=:operatorid and is_delete=false order by name", resultSetMapping = "Mapping.GetAllAreaList")
@NamedNativeQuery(name = "AreaMst.getAreaListbyOperatorIdArealistNot", query = "select area_mst.id,operator_id as operatorid,name,if(is_delete,'Deactive','Active') as statusdisplay,pincode,is_delete as isdelete from area_mst left join(select id from area_mst where find_in_set(id,:arealist)) as excluded on excluded.id=area_mst.id  where  operator_id=:operatorid and is_delete=false and excluded.id is null order by name", resultSetMapping = "Mapping.GetAllAreaList")
@NamedNativeQuery(name = "AreaMst.getAreaListbyOperatorIdArealistIn", query = "select id,operator_id as operatorid,name,if(is_delete,'Deactive','Active') as statusdisplay,pincode,is_delete as isdelete from area_mst where find_in_set(id,:arealist) and operator_id=:operatorid and is_delete=false order by name", resultSetMapping = "Mapping.GetAllAreaList")
@SqlResultSetMapping(name = "Mapping.GetAllAreaList", classes = {
		@ConstructorResult(targetClass = AreaMstDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name="statusdisplay",type = String.class),
				@ColumnResult(name="pincode",type = Integer.class),
				@ColumnResult(name="isdelete",type = Boolean.class)

		}) })

@NamedNativeQuery(name = "AreaMst.getAllAreaList", query = "SELECT area_mst.id,area_mst.name,area_mst.pincode,area_mst.is_delete as isdelete,if(area_mst.is_delete,'Deactive','Active') as statusdisplay, operator.Operator_Name as operatorname, operator.Contact_Number1 as opcontact FROM area_mst JOIN operator ON operator.Operator_ID = area_mst.operator_id WHERE area_mst.is_delete = false", resultSetMapping = "Mapping.AllAreaList")
@SqlResultSetMapping(name = "Mapping.AllAreaList", classes = {
		@ConstructorResult(targetClass = AreaMstDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "pincode", type = Integer.class),
				@ColumnResult(name = "isdelete", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "opcontact", type = Long.class),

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
	private int createdby=0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "is_delete")
	private boolean isdelete=false;
	@Column(name = "is_active")
	private boolean isactive=true;
	@NotNull(message = "pincode is must")
	private Integer pincode;
	@Column(name = "operator_id")
	private int operatorid=0;
	@Column(name = "mso_id")
	private int msoid=0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "retailer_id")
	private int retailerid=0;

	public AreaMst(String name, int operatorid, boolean isactive, String createddate,int pincode) {
		super();
		this.name = name;
		this.isactive = isactive;
		this.operatorid = operatorid;
		this.createddate = createddate;
		this.pincode=pincode;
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
