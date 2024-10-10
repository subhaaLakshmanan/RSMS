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

@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonFilterList", query = "SELECT bsh.smartcard, GROUP_CONCAT(pm.product_name, '(', pm.reference_id, ')' SEPARATOR ', ') AS packagename ,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM  bulk_service_history bsh JOIN  package_master pm ON FIND_IN_SET(pm.id, bsh.adding_package_id)  WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) = :date GROUP BY bsh.id  ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonRefreshList", query = "SELECT bsh.smartcard, GROUP_CONCAT(pm.product_name, '(', pm.reference_id, ')' SEPARATOR ', ') AS packagename ,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM  bulk_service_history bsh JOIN package_master pm ON FIND_IN_SET(pm.id, bsh.adding_package_id) WHERE bsh.remarks = :remarks GROUP BY bsh.id ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonAlacareRemovefilterList", query = "select bsh.smartcard,GROUP_CONCAT(pm.product_name SEPARATOR ',') as packagename,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createdate,bsh.updated_date as updateddate,extend_date as extenddate from bulk_service_history bsh join package_master pm on FIND_IN_SET(pm.id,bsh.package_id) where bsh.remarks = :remarks  and  date(bsh.created_date) = :date   group by bsh.id order by bsh.id desc", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonAlacareRemoveRefreshList", query = "SELECT bsh.smartcard,coalesce(GROUP_CONCAT(pm.product_name SEPARATOR ', '),'0') AS packagename,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createdate,bsh.updated_date as updateddate,extend_date as extenddate FROM bulk_service_history bsh JOIN package_master pm ON FIND_IN_SET(pm.id, bsh.package_id) WHERE bsh.remarks = :remarks GROUP BY bsh.id ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendFilterList", query = "SELECT bsh.smartcard,'-' as packagename,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM bulk_service_history bsh WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) = :date ORDER BY  bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendRefreshList", query = "select bsh.smartcard,'-' as packagename,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM bulk_service_history bsh where bsh.remarks = :remarks order by bsh.id desc", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@SqlResultSetMapping(name = "Mapping.GetBulkAddonFilterLis", classes = {
		@ConstructorResult(targetClass = BulkServiceDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name="packagename",type = String.class),
				@ColumnResult(name = "addingpackageid", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name="updateddate",type = String.class),
				@ColumnResult(name="extenddate",type = String.class)
				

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
