package com.ridsys.rsms.models;


import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@Table(name="roles",uniqueConstraints = {@UniqueConstraint(columnNames = "name")})
public class Role {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Enumerated(EnumType.STRING)
	@Column(length = 20,name = "role_name")
	private ERole name;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name="expiry_date")
	private String expiry_date;
	private int useragent;
			

}
