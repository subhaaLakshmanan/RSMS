package com.ridsys.rsms.models;

import java.math.BigDecimal;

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

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "PermissionMaster.getAllPermissionMasters", query = "select id,operation_name as operationName from permission_master where isactive=1", resultSetMapping = "Mapping.GetPermissionList")
@NamedNativeQuery(name = "PermissionMaster.getNotAvailablePermissionMasterByPermissionList", query = "select id,operation_name as operationName from permission_master where isactive=1 and id not in (:permissionlist)", resultSetMapping = "Mapping.GetPermissionList")
@NamedNativeQuery(name = "PermissionMaster.getAvailablePermissionMasterByPermissionList", query = "select id,operation_name as operationName from permission_master where isactive=1 and find_in_set(id,:permissionlist)", resultSetMapping = "Mapping.GetPermissionList")
@SqlResultSetMapping(name = "Mapping.GetPermissionList", classes = {
		@ConstructorResult(targetClass = PermissionMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "operationName", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "permission_master")
public class PermissionMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "operation_name")
	private String operationName;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createdDate;
	private boolean isactive = true;
	@Column(name = "nick_name")
	private String nickName;

	public PermissionMaster(int id, String operationName) {
		super();
		this.id = id;
		this.operationName = operationName;
	}

}
