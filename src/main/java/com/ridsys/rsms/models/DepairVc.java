package com.ridsys.rsms.models;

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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.BlockReportDTO;
import com.ridsys.rsms.DTO.DepairDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "DepairVc.getDepairReport", query = "select sm.id as subid,sm.customer_name as customername,d.vc as smartcard,d.android_id androidid,d.updated_date as logdate,sm.address as address,op.operator_name as operator from Depair_vc as d,subscriber_mst as sm ,operator as op,subscriber_accounts as sa where sm.operator_id=op.operator_id and sm.smartcard=d.vc  and sm.id=sa.sub_id", resultSetMapping = "Mapping.getDepairReport")
@SqlResultSetMapping(name = "Mapping.getDepairReport", classes = {
		@ConstructorResult(targetClass = DepairDTO.class, columns = {
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "androidid", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "operator", type = Integer.class) }) })
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Depair_vc")
public class DepairVc {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column( name="android_id")
	private String androidid;
	private String vc;
	@Column( name="updated_Date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updateddate;
	
	
}
