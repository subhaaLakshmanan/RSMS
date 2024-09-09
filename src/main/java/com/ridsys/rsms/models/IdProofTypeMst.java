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
@Table(name="id_proof_type_mst",uniqueConstraints = {@UniqueConstraint(columnNames = "proof_name")})
public class IdProofTypeMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "proof_name")
	private String proofname;
	@Column(name = "created_by")
	private int createdby;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private LocalDateTime updatedate;
	@Column(name = "is_delete")
	private boolean isdelete;
	@Column(name = "is_active")
	private boolean isactive;
	@Column(name = "mso_id")
	private int msoid;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private LocalDateTime createddate;
}
