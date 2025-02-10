package com.ridsys.rsms.models;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.Mapping;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.StreetDTO;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedNativeQuery;
import javax.persistence.OneToOne;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "StreetMst.getAllStreetListByAreaId", query = "select am.name as areaname,sm.id,sm.area_id as areaid,sm.name,sm.is_active as isactive,if(sm.is_delete,'Deactive','Active') as statusdisplay,sm.is_delete as isdelete from street_mst as sm,area_mst as am where am.id = sm.area_id and sm.area_id=:areaid", resultSetMapping = "Mapping.GetAllStreetListByArea")
@NamedNativeQuery(name = "StreetMst.getStreetById", query = "select am.name as areaname,sm.id,sm.area_id as areaid,sm.name,sm.is_active as isactive,if(sm.is_delete,'Deactive','Active') as statusdisplay,sm.is_delete as isdelete from street_mst as sm,area_mst as am where am.id = sm.area_id and sm.id=:id", resultSetMapping = "Mapping.GetAllStreetListByArea")
@SqlResultSetMapping(name = "Mapping.GetAllStreetListByArea", classes = {
		@ConstructorResult(targetClass = StreetDTO.class, columns = {

				@ColumnResult(name = "areaname", type = String.class), @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "areaid", type = Integer.class), @ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "isdelete", type = Boolean.class)

		}) })

@NamedNativeQuery(name = "StreetMst.getAllStreetList", query = "select sm.id,sm.name as name,am.name as areaname,op.Operator_Name as opertorname,sm.is_delete as isdelete,if(sm.is_delete,'Deactive','Active') as statusdisplay from street_mst sm join area_mst am on am.id=sm.area_id join operator op on op.operator_id=am.operator_id where sm.is_delete=false", resultSetMapping = "Mapping.AllStreetList")
@SqlResultSetMapping(name = "Mapping.AllStreetList", classes = {
		@ConstructorResult(targetClass = StreetDTO.class, columns = { @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "opertorname", type = String.class),
				@ColumnResult(name = "isdelete", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),

		}) })

@NamedNativeQuery(name = "StreetMst.getAllStreetListByOpidAreaid", query = " select st.id as id ,st.name as name from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join area_mst as ar on ar.id=sm.area_id join operator as op on op.operator_id=sm.operator_id join street_mst as st on st.id=sm.street_id where  sm.operator_id=:operatorid and op.operator_id=ar.operator_id and  sm.area_id=:areaid and st.area_id=ar.id  group by st.id", resultSetMapping = "Mapping.GetStreetByOPArea")
@SqlResultSetMapping(name = "Mapping.GetStreetByOPArea", classes = {
		@ConstructorResult(targetClass = StreetDTO.class, columns = { 
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				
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
	private int areaid = 0;
	private String name;
	@Column(name = "created_by")
	private int createdby = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "is_delete")
	private boolean isdelete = false;
	@Column(name = "is_active")
	private boolean isactive = true;
	@Column(name = "mso_id")
	private int msoid = 0;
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
