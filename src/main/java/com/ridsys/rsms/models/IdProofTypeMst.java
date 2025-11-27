package com.ridsys.rsms.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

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
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "IdProofTypeMst.getAllIdProofList", query = "select id,proof_name as proofname,is_active as isactive,if(is_delete,'Deactive','Active')as statusdisplay,created_date as createddate,is_delete as isdelete from id_proof_type_mst order by id", resultSetMapping = "Mapping.GetAllIdProof")
@NamedNativeQuery(name = "IdProofTypeMst.getIdProofTypeById", query = "select id,proof_name as proofname,is_active as isactive,if(is_delete,'Deactive','Active')as statusdisplay,created_date as createddate,is_delete as isdelete from id_proof_type_mst where id=:id", resultSetMapping = "Mapping.GetAllIdProof")
@SqlResultSetMapping(name = "Mapping.GetAllIdProof", classes = {
		@ConstructorResult(targetClass = IdProofTypeMst.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "proofname", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "isdelete", type = Boolean.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "id_proof_type_mst", uniqueConstraints = { @UniqueConstraint(columnNames = "proof_name") })
public class IdProofTypeMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "proof_name")
	private String proofname;
	@Column(name = "created_by")
	private int createdby = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updatedate;
	@Column(name = "is_delete")
	private boolean isdelete = false;
	@Column(name = "is_active")
	private boolean isactive = true;
	@Column(name = "mso_id")
	private int msoid = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Transient
	private String statusdisplay;

	public IdProofTypeMst(int id, String proofname, boolean isactive, String statusdisplay, String createddate,
			boolean isdelete) {
		super();
		this.id = id;
		this.proofname = proofname;
		this.isactive = isactive;
		this.createddate = createddate;
		this.statusdisplay = statusdisplay;
		this.isdelete = isdelete;
	}

	public IdProofTypeMst(String proofname, boolean isactive, boolean isdelete, String createddate) {
		super();
		this.proofname = proofname;
		this.isdelete = isdelete;
		this.isactive = isactive;
		this.createddate = createddate;
	}

}
