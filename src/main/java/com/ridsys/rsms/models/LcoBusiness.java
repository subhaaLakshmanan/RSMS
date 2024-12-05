package com.ridsys.rsms.models;

import org.antlr.v4.runtime.misc.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "lco_business", uniqueConstraints = { @UniqueConstraint(columnNames = "name") })
public class LcoBusiness {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotNull
	private String name;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	private boolean isactive = true;

	public LcoBusiness(String name, boolean isactive, String createddate) {
		super();
		this.name = name;
		this.createddate = createddate;
		this.isactive = isactive;
	}

}
