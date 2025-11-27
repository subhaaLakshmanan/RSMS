package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.LcoMembershipFUPDTO;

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
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "operatorMembershipFUP.getlcoMembershipFUPList", query = "SELECT omf.id,op.operator_name as operatorname,omf.operator_id as operatorid,lgm.id AS lcogroupid,lgm.group_name as groupname,omf.usedCount as usedcount, omf.shareCount as sharecount,concat(omf.usedCount,'/',omf.shareCount) as usedsharecount,omf.createdate as createddate,omf.updatedate as updateddate FROM operator_membership_FUP omf JOIN operator op ON op.operator_id = omf.operator_id JOIN  lco_group_master lgm ON op.lco_group_id = lgm.id;", resultSetMapping = "Mapping.GetOperatorMembershipFUP")
@SqlResultSetMapping(name = "Mapping.GetOperatorMembershipFUP", classes = {
		@ConstructorResult(targetClass = LcoMembershipFUPDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "groupname", type = String.class),
				@ColumnResult(name = "usedcount", type = Integer.class),
				@ColumnResult(name = "sharecount", type = Integer.class),
				@ColumnResult(name = "usedsharecount", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "operator_membership_FUP")
public class operatorMembershipFUP {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "operator_id")
	private int operatorid = 0;
	private int usedCount = 0;
	private int shareCount = 0;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdate;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedate;

	public operatorMembershipFUP(int operatorid, int usedCount, int shareCount, String createdate) {
		super();
//		System.out.println("*****operatorid" + operatorid + "usedcount:" + usedCount + "sharecount:" + shareCount
//				+ "createddate:" + createdate);
		this.operatorid = operatorid;
		this.usedCount = usedCount;
		this.shareCount = shareCount;
		this.createdate = createdate;
	}

}
