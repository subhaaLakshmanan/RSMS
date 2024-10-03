package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.BulkServiceDTO;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "BulkServiceHistory.getFirstimeActivationFilterlist", query = "SELECT bsh.smartcard,bsh.package_id as packageid,bsh.adding_package_id as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks FROM bulk_service_history bsh WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) =:date ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getFirstTimeActivationRefresh", query = "SELECT bsh.smartcard,bsh.package_id as packageid,bsh.adding_package_id as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks FROM bulk_service_history bsh WHERE bsh.remarks = :remarks  ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getDeactivationFilterlist", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as packageid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks from bulk_service_history bsh where bsh.remarks = :remarks and  date(bsh.created_date) = :date order by bsh.id desc ", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getDeactivationRefresh", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as packageid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks from bulk_service_history bsh where bsh.remarks = :remarks  order by bsh.id desc ", resultSetMapping = "Mapping.GetFirstTimeDetails")
@SqlResultSetMapping(name = "Mapping.GetFirstTimeDetails", classes = {
		@ConstructorResult(targetClass = BulkServiceDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "addingpackageid", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bulk_service_history")
public class BulkServiceHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String smartcard;
	@Column(name = "package_id")
	private String packageid;
	@Column(name = "adding_package_id")
	private String addingpackageid;
	private String status;
	@Column(name = "extend_date")
	private String extenddate;
	private String remarks;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "request_id")
	private int requestid;

	public BulkServiceHistory(String smartcard, String status, String remarks, String createddate) {
		super();
		this.smartcard = smartcard;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
	}

	public BulkServiceHistory(String smartcard, String packageid, String remarks, String createddate,String status) {
		super();
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
	}

	
	
}
