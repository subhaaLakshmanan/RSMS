package com.ridsys.rsms.models;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.Mapping;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.StreetDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "StreetMst.getAllStreetListByAreaId", query = "select am.name as areaname,sm.id,sm.area_id as areaid,sm.name,sm.is_active as isactive,if(sm.is_active,'Active','Deactive') as statusdisplay from street_mst as sm,area_mst as am where am.id = sm.area_id and sm.area_id=:areaid", resultSetMapping = "Mapping.GetAllStreetListByArea")
@NamedNativeQuery(name = "StreetMst.getStreetById", query = "select am.name as areaname,sm.id,sm.area_id as areaid,sm.name,sm.is_active as isactive,if(sm.is_active,'Active','Deactive') as statusdisplay from street_mst as sm,area_mst as am where am.id = sm.area_id and sm.id=:id", resultSetMapping = "Mapping.GetAllStreetListByArea")
@SqlResultSetMapping(name = "Mapping.GetAllStreetListByArea", classes = {
		@ConstructorResult(targetClass = StreetDTO.class, columns = {

				@ColumnResult(name = "areaname", type = String.class), @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "areaid", type = Integer.class), @ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "street_mst", uniqueConstraints = { @UniqueConstraint(columnNames = "name") })
public class StreetMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
//	@OneToOne(cascade =  CascadeType.MERGE)
//	@JoinColumn(name="area_id",referencedColumnName = "id")
	@Column(name = "area_id")
	private int areaid;
	private String name;
	@Column(name = "created_by")
	private int createdby;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "is_delete")
	private boolean isdelete;
	@Column(name = "is_active")
	private boolean isactive;
	@Column(name = "mso_id")
	private int msoid;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;

	public StreetMst(String name, int areaid, boolean isactive, String createddate) {
		super();
		this.areaid = areaid;
		this.name = name;
		this.isactive = isactive;
		this.createddate = createddate;
	}

}
