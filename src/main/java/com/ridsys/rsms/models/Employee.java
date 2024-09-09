package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Data
@Table(name="employee",uniqueConstraints = {@UniqueConstraint(columnNames = "Employee_Name")})
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="EmployeeID")
	private int employeeid;
	@Column(name="Employee_Name")
	private String employeename;
	@Column(name="User_ID")
	private String userid;
	@Column(name="Password")
	private String password;
	@Column(name="User_Role",columnDefinition = "BIGINT")
	private Long userrole;
	@JsonFormat(pattern = "yyyy:MM:dd")
	@Column(name="Created_On")
	private String createdon;
	@Column(name="Isactive")
	private String isactive;
	@JsonFormat(pattern = "yyyy:MM:dd")
	@Column(name="Last_Log")
	private String lastlog;
	@Column(name="mso_id")
	private int msoid;


}
