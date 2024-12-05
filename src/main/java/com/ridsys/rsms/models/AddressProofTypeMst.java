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

@NamedNativeQuery(name = "AddressProofTypeMst.getAllAddressProofList", query = "select id,address_name as addressname,is_active as isactive,if(is_delete,'Deactive','Active') as statusdisplay,created_date as createddate from address_proof_type_mst order by id", resultSetMapping = "Mapping.GetAllAddressProof")
@NamedNativeQuery(name = "AddressProofTypeMst.getAddressProofMasterById", query = "select id,address_name as addressname,is_active as isactive,if(is_delete,'Deactive','Active') as statusdisplay,created_date as createddate from address_proof_type_mst where id=:id", resultSetMapping = "Mapping.GetAllAddressProof")
@SqlResultSetMapping(name = "Mapping.GetAllAddressProof", classes = {
		@ConstructorResult(targetClass = AddressProofTypeMst.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "addressname", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "address_proof_type_mst", uniqueConstraints = { @UniqueConstraint(columnNames = "address_name") })
public class AddressProofTypeMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "address_name")
	private String addressname;
	@Column(name = "created_by")
	private int createdby=0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updatedate;
	@Column(name = "is_delete")
	private boolean isdelete=false;
	@Column(name = "is_active")
	private boolean isactive=true;
	@Column(name = "mso_id")
	private int msoid=0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Transient
	private String statusdisplay;

	public AddressProofTypeMst(int id, String addressname, boolean isactive, String statusdisplay, String createddate) {
		super();
		this.id = id;
		this.addressname = addressname;
		this.isactive = isactive;
		this.createddate = createddate;
		this.statusdisplay = statusdisplay;
	}

	public AddressProofTypeMst(String addressname, boolean isactive, boolean isdelete, String createddate) {
		super();
		this.addressname = addressname;
		this.isdelete = isdelete;
		this.isactive = isactive;
		this.createddate = createddate;
	}

}
