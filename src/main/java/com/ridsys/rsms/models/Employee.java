package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Data
@Table(name="employee",uniqueConstraints = {@UniqueConstraint(columnNames = "Employee_Name")})
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="EmployeeID")
	private int employeeid=0;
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
	private int msoid=0;


}
