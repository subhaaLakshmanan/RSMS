package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.LcoGroupDTO;
import com.ridsys.rsms.DTO.OperatorDTO;

import jakarta.persistence.AssociationOverride;
import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;


@NamedNativeQuery(name = "LcoGroupMaster.getLcoGroupList", query = "SELECT id, group_name as groupName,created_date as createdDate,if(is_active,'Active','Deactive') as isactiveDisplay from lco_group_master", resultSetMapping = "Mapping.GetLcoGroupList")
@SqlResultSetMapping(name = "Mapping.GetLcoGroupList", classes = {
		@ConstructorResult(targetClass = LcoGroupDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "groupName", type = String.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "isactiveDisplay", type = String.class),
						}) })

@NamedNativeQuery(name = "LcoGroupMaster.getMembershipCount", query = "select lcm.id,lcm.group_name as groupname,count(op.operator_id) as count from operator op join lco_group_master lcm on lcm.id=op.lco_group_id group by op.lco_group_id order by lcm.id", resultSetMapping = "Mapping.GetReportDetails")
@SqlResultSetMapping(name = "Mapping.GetReportDetails", classes = {
		@ConstructorResult(targetClass = LcoGroupDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name="groupname",type = String.class),
				@ColumnResult(name = "count", type = Integer.class),
			
						}) })



@Entity
@Data
@NoArgsConstructor
@Table(name = "lco_group_master",uniqueConstraints = {@UniqueConstraint(columnNames = "group_name")})
public class LcoGroupMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String group_name;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="created_date")
	private String createddate;
	@Column(name="is_active")
	private boolean isactive;
	public LcoGroupMaster(String group_name, boolean isactive, String createddate) {
		super();
		this.group_name = group_name;
		this.createddate = createddate;
		this.isactive = isactive;
	}
	
	
}
