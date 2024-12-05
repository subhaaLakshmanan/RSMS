package com.ridsys.rsms.models;

import java.util.HashSet;
import java.util.Set;

//import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.UniqueConstraint;

import com.ridsys.rsms.DTO.UserRoleDTO;

import javax.persistence.Table;
import javax.persistence.JoinColumn;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "User.getAllUserRoleList", query = "select u.id, u.username,u.password,u.email,r.role_name as rolename,r.expiry_date as expirydate,r.isactive,if(r.isactive,'Active','Deactive') as statusdisplay,u.created_date as createddate from users u join user_roles ur on ur.user_id=u.id join roles r on r.id=ur.role_id", resultSetMapping = "Mapping.GetAllRoleUserList")
@NamedNativeQuery(name = "User.getUserDetailsById", query = "select u.id, u.username,u.password,u.email,r.role_name as rolename,r.expiry_date as expirydate,r.isactive,if(r.isactive,'Active','Deactive') as statusdisplay,u.created_date as createddate from users u join user_roles ur on ur.user_id=u.id join roles r on r.id=ur.role_id where u.id=:id", resultSetMapping = "Mapping.GetAllRoleUserList")
@SqlResultSetMapping(name = "Mapping.GetAllRoleUserList", classes = {
		@ConstructorResult(targetClass = UserRoleDTO.class, columns = { @ColumnResult(name = "id", type = Long.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "rolename", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "users", uniqueConstraints = { @UniqueConstraint(columnNames = "username"),
		@UniqueConstraint(columnNames = "email") })
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String username;
	private String email;
	private String createdby;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	private String password;
	private boolean isactive = true;

	public User(String username, String email, String password) {
		this.username = username;
		this.email = email;
		this.password = password;
	}

	public User(String username, String email, String password, String createddate, String createdby) {
		this.username = username;
		this.email = email;
		this.password = password;
		this.createddate = createddate;
		this.createdby = createdby;
	}

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
	private Set<Role> roles = new HashSet<>();

}
