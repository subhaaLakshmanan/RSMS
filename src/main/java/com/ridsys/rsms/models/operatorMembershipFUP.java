package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.LcoMembershipFUPDTO;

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
import lombok.Data;
import lombok.NoArgsConstructor;


@NamedNativeQuery(name = "operatorMembershipFUP.getlcoMembershipFUPList", query = "SELECT omf.id,op.operator_name as operatorname,omf.operator_id as operatorid,lgm.id AS lcogroupid,lgm.group_name as groupname,omf.usedCount as usedcount, omf.shareCount as sharecount,concat(omf.usedCount,'/',omf.shareCount) as usedsharecount,omf.createdate as createddate,omf.updatedate as updateddate FROM operator_membership_FUP omf JOIN operator op ON op.operator_id = omf.operator_id JOIN  lco_group_master lgm ON op.lco_group_id = lgm.id;", resultSetMapping = "Mapping.GetOperatorMembershipFUP")
@SqlResultSetMapping(name = "Mapping.GetOperatorMembershipFUP", classes = {
		@ConstructorResult(targetClass = LcoMembershipFUPDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name="operatorid",type = Integer.class),
				@ColumnResult(name="lcogroupid",type = Integer.class),
				@ColumnResult(name="groupname",type = String.class),
				@ColumnResult(name="usedcount",type = Integer.class),
				@ColumnResult(name="sharecount",type = Integer.class),
				@ColumnResult(name="usedsharecount",type = String.class),
				@ColumnResult(name="createddate",type = String.class),
				@ColumnResult(name="updateddate",type = String.class)

		}) })



@Entity
@Data
@NoArgsConstructor
@Table(name="operator_membership_FUP")
public class operatorMembershipFUP {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "operator_id")
	private int operatorid;
	private int usedCount;
	private int shareCount;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdate;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedate;

	public operatorMembershipFUP(int operatorid, int usedCount, int shareCount, String createdate) {
		super();
		System.out.println("*****operatorid"+operatorid+"usedcount:"+usedCount+"sharecount:"+shareCount+"createddate:"+createdate);
		this.operatorid = operatorid;
		this.usedCount = usedCount;
		this.shareCount = shareCount;
		this.createdate = createdate;
	}

	

}
