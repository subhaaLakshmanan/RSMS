package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.LcoGroupDTO;
import com.ridsys.rsms.DTO.OperatorDTO;

import javax.persistence.AssociationOverride;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "LcoGroupMaster.getLcoGroupList", query = "SELECT id, group_name as groupName,created_date as createdDate,if(is_active,'Active','Deactive') as isactiveDisplay from lco_group_master", resultSetMapping = "Mapping.GetLcoGroupList")
@SqlResultSetMapping(name = "Mapping.GetLcoGroupList", classes = {
		@ConstructorResult(targetClass = LcoGroupDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "groupName", type = String.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "isactiveDisplay", type = String.class), }) })

@NamedNativeQuery(name = "LcoGroupMaster.getMembershipCount", query = "SELECT lcm.id,lcm.group_name as groupname,COUNT(op.operator_id) AS count,round((COUNT(op.operator_id) * 100 / (SELECT COUNT(*) FROM operator))) AS percentage FROM operator op JOIN lco_group_master lcm ON op.lco_group_id = lcm.id where op.Isactive='true' GROUP BY op.lco_group_id ORDER BY lcm.id", resultSetMapping = "Mapping.GetReportDetails")
@SqlResultSetMapping(name = "Mapping.GetReportDetails", classes = {
		@ConstructorResult(targetClass = LcoGroupDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "groupname", type = String.class),
				@ColumnResult(name = "count", type = Integer.class),
				@ColumnResult(name="percentage",type = Integer.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "lco_group_master", uniqueConstraints = { @UniqueConstraint(columnNames = "group_name") })
public class LcoGroupMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String group_name;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "is_active")
	private boolean isactive = true;

	public LcoGroupMaster(String group_name, boolean isactive, String createddate) {
		super();
		this.group_name = group_name;
		this.createddate = createddate;
		this.isactive = isactive;
	}

}
