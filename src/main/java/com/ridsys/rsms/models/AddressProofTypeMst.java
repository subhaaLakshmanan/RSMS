package com.ridsys.rsms.models;

import java.time.LocalDateTime;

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
@Table(name="address_proof_type_mst",uniqueConstraints = {@UniqueConstraint(columnNames = "address_name")})
public class AddressProofTypeMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "address_name")
	private String addressname;
	@Column(name = "created_by")
	private int createdby;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updatedate;
	@Column(name = "is_delete")
	private boolean isdelete;
	@Column(name = "is_active")
	private boolean isactive;
	@Column(name = "mso_id")
	private int msoid;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;

}
