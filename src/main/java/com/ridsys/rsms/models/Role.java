package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Role.FindAllRoles", query = "select id,role_name as name,created_date ,expiry_date ,useragent from roles", resultSetMapping = "Mapping.GetAllRoles")
@NamedNativeQuery(name = "Role.FindRolesExceptOpSubSublco", query = "select id,role_name as name,created_date ,expiry_date ,useragent from roles where id not in(2,4,5,11,12,13,14)", resultSetMapping = "Mapping.GetAllRoles")
@SqlResultSetMapping(name = "Mapping.GetAllRoles", classes = { @ConstructorResult(targetClass = Role.class, columns = {
		@ColumnResult(name = "id", type = Integer.class),
		@ColumnResult(name = "name", type = String.class),
		@ColumnResult(name = "created_date", type = String.class),
		@ColumnResult(name = "expiry_date", type = String.class),
		@ColumnResult(name = "useragent", type = Integer.class)

}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "roles", uniqueConstraints = { @UniqueConstraint(columnNames = "role_name") })
public class Role {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Enumerated(EnumType.STRING)
	@Column(length = 20, name = "role_name")
	private ERole name;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "expiry_date")
	private String expiry_date;
	private int useragent = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	private String created_date;
	private boolean isactive = true;

	public Role(Integer id, String name, String created_date, String expiry_date, int useragent) {
		super();
		this.id = id;
		this.name = ERole.valueOf(name);
		this.expiry_date = expiry_date;
		this.useragent = useragent;
		this.created_date = created_date;
	}

}
