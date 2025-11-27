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

@NamedNativeQuery(name = "PermissionMaster.getAllPermissionMasters", query = "select id,operation_name as operationName,nick_name as nickName,isactive from permission_master where isactive=1", resultSetMapping = "Mapping.GetPermissionList")
@NamedNativeQuery(name = "PermissionMaster.getNotAvailablePermissionMasterByPermissionList", query = "select pm.id,pm.operation_name as operationName,nick_name as nickName,isactive from permission_master pm left join (select id from permission_master where find_in_set(id,:permissionlist)) as excluded on excluded.id=pm.id where isactive=1 and excluded.id is null order by pm.operation_name", resultSetMapping = "Mapping.GetPermissionList")
@NamedNativeQuery(name = "PermissionMaster.getAvailablePermissionMasterByPermissionList", query = "select id,operation_name as operationName,nick_name as nickName,isactive from permission_master where isactive=1 and id in :permissionlist", resultSetMapping = "Mapping.GetPermissionList")
@NamedNativeQuery(name = "PermissionMaster.getAvailablePermissionNamesByPermissionList", query = "SELECT id,operation_name AS operationName,nick_name AS nickName, CASE  WHEN id IN :permissionlist THEN 1  ELSE 0 END AS isactive FROM permission_master WHERE isactive = 1", resultSetMapping = "Mapping.GetPermissionList")

@SqlResultSetMapping(name = "Mapping.GetPermissionList", classes = {
		@ConstructorResult(targetClass = PermissionMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "operationName", type = String.class),
				@ColumnResult(name = "nickName", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class)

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

	public PermissionMaster(int id, String operationName, String nickName, boolean isactive) {
		super();
		this.id = id;
		this.operationName = operationName;
		this.nickName = nickName;
		this.isactive = isactive;
	}

}
